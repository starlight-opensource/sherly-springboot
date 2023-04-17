package org.oswh.sherly.service.login;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.servlet.ServletUtil;
import org.oswh.sherly.common.constants.RedisKey;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.exception.BizException;
import org.oswh.sherly.common.util.GlobalPropertiesUtil;
import org.oswh.sherly.common.util.IpUtil;
import org.oswh.sherly.common.util.JwtUtil;
import org.oswh.sherly.controller.login.dto.LoginReqDTO;
import org.oswh.sherly.controller.login.dto.LoginRespDTO;
import org.oswh.sherly.controller.login.dto.LoginTenantRespDTO;
import org.oswh.sherly.dao.menu.MenuDao;
import org.oswh.sherly.dao.role.RoleMenuDao;
import org.oswh.sherly.dao.tenant.TenantDao;
import org.oswh.sherly.dao.user.AccountUserDao;
import org.oswh.sherly.dao.user.UserDao;
import org.oswh.sherly.dao.user.UserRoleDao;
import org.oswh.sherly.manager.log.LoginLogManager;
import org.oswh.sherly.model.*;
import org.oswh.sherly.other.security.model.LoginUserDetails;
import org.oswh.sherly.other.security.model.RedisSecurityModel;
import org.oswh.sherly.other.security.model.SecurityModel;
import org.oswh.sherly.other.security.util.SecurityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.exception.enums.AdminErrorEnum.*;
import static org.oswh.sherly.controller.log.enums.LoginResultEnum.*;
import static org.oswh.sherly.controller.log.enums.LoginTypeEnum.PASSWORD;
import static org.oswh.sherly.controller.menu.enums.MenuTypeEnum.DIR;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
@Service
public class LoginService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Resource
    private UserDao userDao;

    @Resource
    private AccountUserDao accountUserDao;

    @Resource
    private TenantDao tenantDao;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private LoginLogManager loginLogManager;

    @Resource
    private UserRoleDao userRoleDao;

    @Resource
    private MenuDao menuDao;

    @Resource
    private RoleMenuDao roleMenuDao;

    /**
     * 登录
     * @param dto
     * @param request
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public LoginRespDTO login(LoginReqDTO dto, HttpServletRequest request) {

        // 因为登录前不存在Authentication，必须手动设置特殊操作数据库code，
        SecurityModel securityModel = new SecurityModel();
        securityModel.setTenantCode(GlobalPropertiesUtil.SHERLY_PROPERTIES.getDefaultDb());
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(securityModel, null));

        // 如果登录信息包含租户需要做的处理
        this.dealWithTenantCode(dto);

        LoginUserDetails loginUserDetails;
        try {
            loginUserDetails = this.authenticate(dto.getPhone(), dto.getPassword());
        } catch (Exception e) {
            if (e instanceof BizException) {
                BizException exception = (BizException) e;
                if (exception.getCode().equals(ERR_USR_PWD.getCode())) {
                    loginLogManager.saveOne(request, dto.getPhone(), CHECK_FAIL, PASSWORD);
                } else if (exception.getCode().equals(FORBIDDEN.getCode())) {
                    loginLogManager.saveOne(request, dto.getPhone(), DISABLE, PASSWORD);
                }
            }
            throw e;
        }

        this.updateCache(loginUserDetails, null, request);

        // 获取sessionId作为token内容
        String sessionId = loginUserDetails.getSessionId();

        // 生成token返回前端
        LoginRespDTO loginRespDTO = new LoginRespDTO(JwtUtil.generateToken(sessionId));

        // 记录日志
        loginLogManager.saveOne(request, dto.getPhone(), SUCCESS, PASSWORD);

        return loginRespDTO;
    }

    /**
     * 处理登录时携带租户code情况
     * @param dto
     */
    private void dealWithTenantCode(LoginReqDTO dto) {
        if (StrUtil.isNotBlank(dto.getTenantCode())) {
            TenantDO tenantDO = tenantDao.getByTenantCode(dto.getTenantCode());
            // 如果租户不存在
            if (tenantDO == null) {
                throw new BizException(TENANT_MISS);
            }

            // 如果在选择租户下无该账号
            AccountUserDO accountUserDO = accountUserDao.getByPhone(dto.getPhone());
            List<String> split = StrUtil.split(accountUserDO.getTenantData(), ",");
            if (!split.contains(dto.getTenantCode())) {
                throw new BizException(NOT_IN_ACCOUNT);
            }

            // 如果选择的租户已过期
            if (tenantDO.getExpireTime().getTime() <= System.currentTimeMillis()) {
                throw new BizException(TENANT_EXPIRED, tenantDO.getTenantName());
            }
            // 校验租户是否可用，如果可用，那么最近登陆租户切换成该租户code
            accountUserDO.setLastLoginTenantCode(dto.getTenantCode());
            accountUserDao.updateById(accountUserDO);
        }
    }

    /**
     * 更新用户登录信息
     * @param userDO
     * @param request
     */
    private void updateUser(UserDO userDO, HttpServletRequest request) {
        String ip = ServletUtil.getClientIP(request);
        userDO.setLastLoginTime(new Date());
        userDO.setLastLoginIp(ip);
        userDao.updateById(userDO);
    }

    /**
     * 登出
     */
    public void logout() {
        redisTemplate.delete(RedisKey.SESSION_ID + SecurityUtil.getSessionId());
    }

    /**
     * 可用租户列表
     * @param phone
     * @return
     */
    public List<LoginTenantRespDTO> availableList(String phone) {

        AccountUserDO accountUserDO = accountUserDao.getByPhone(phone);
        List<String> tenantCodes = StrUtil.split(accountUserDO.getTenantData(), ",");
        List<TenantDO> tenantDOs = tenantDao.listAvailableByTenantCodes(tenantCodes);
        if (CollectionUtils.isEmpty(tenantDOs)) {
            throw new BizException(NO_TENANT);
        }

        return tenantDOs.stream().map(e -> {
            LoginTenantRespDTO vo = new LoginTenantRespDTO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).collect(Collectors.toList());

    }

    /**
     * 切换登录租户
     */
    @Transactional(rollbackFor = Exception.class)
    public void loginChange(String tenantCode, HttpServletRequest request) {
        String phone = SecurityUtil.getPhone();
        String sessionId = SecurityUtil.getSessionId();

        SecurityModel securityModel = new SecurityModel();
        securityModel.setTenantCode(GlobalPropertiesUtil.SHERLY_PROPERTIES.getDefaultDb());
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(securityModel, null));
        AccountUserDO accountUserDO = accountUserDao.getByPhone(phone);
        accountUserDO.setLastLoginTenantCode(tenantCode);
        accountUserDao.updateById(accountUserDO);

        LoginUserDetails loginUserDetails = this.loadUserByPhone(phone);
        this.updateCache(loginUserDetails, sessionId, request);
    }

    public void updateCache(LoginUserDetails loginUserDetails, String sessionId, HttpServletRequest request) {
        // redis缓存登录用户信息
        RedisSecurityModel redisSecurityModel = loginUserDetails.getRedisSecurityModel(request);
        UserOnline userOnline = redisSecurityModel.getUserOnline();
        userOnline.setAddress(IpUtil.getAddress(userOnline.getIp()));
        redisSecurityModel.setUserOnline(userOnline);
        if (sessionId != null) {
            redisSecurityModel.getSecurityModel().setSessionId(sessionId);
        }

        // 权限信息更新到redis
        redisTemplate.opsForValue().set(RedisKey.SESSION_ID + redisSecurityModel.getSecurityModel().getSessionId(), redisSecurityModel, 6, TimeUnit.HOURS);

        // 更新用户信息
        this.updateUser(loginUserDetails.getUserDO(), request);
    }

    /**
     * 可用租户列表
     * @param dto
     * @return
     */
    public List<LoginTenantRespDTO> availableListCheck(LoginReqDTO dto) {
        AccountUserDO accountUserDO = accountUserDao.getByPhone(dto.getPhone());
        if (accountUserDO == null) {
            throw new BizException(NO_REGISTER);
        }
        if (!passwordEncoder.matches(dto.getPassword(), accountUserDO.getPassword())) {
            throw new BizException(ERR_USR_PWD);
        }
        List<String> tenantCodes = StrUtil.split(accountUserDO.getTenantData(), ",");
        List<TenantDO> tenantDOs = tenantDao.listAvailableByTenantCodes(tenantCodes);

        if (CollectionUtils.isEmpty(tenantDOs)) {
            throw new BizException(NO_TENANT);
        }

        return tenantDOs.stream().map(e -> {
            LoginTenantRespDTO vo = new LoginTenantRespDTO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).collect(Collectors.toList());
    }

    public LoginUserDetails authenticate(String phone, String password) {
        LoginUserDetails userDetails = this.loadUserByPhone(phone);

         if (passwordEncoder.matches(password, userDetails.getPassword())) {
            return userDetails;
        } else {
            throw new BizException(ERR_USR_PWD);
        }
    }

    public LoginUserDetails loadUserByPhone(String phone) {
        // 查询用户账户信息
        AccountUserDO accountUserDO = accountUserDao.getByPhone(phone);
        if (accountUserDO == null) {
            throw new BizException(NO_REGISTER);
        }

        // 租户过期校验
        String lastLoginTenantCode = accountUserDO.getLastLoginTenantCode();
        TenantDO tenantDO = tenantDao.getByTenantCode(lastLoginTenantCode);
        if (tenantDO.getExpireTime().getTime() <= System.currentTimeMillis()) {
            throw new BizException(TENANT_EXPIRED, tenantDO.getTenantName());
        }

        SecurityUtil.setOperateTenantCode(accountUserDO.getLastLoginTenantCode());

        // 根据查询参数查询用户信息
        UserDO userDO = userDao.getByPhone(phone);

        if (userDO.getUsable() == UsableEnum.DISABLE) {
            throw new BizException(FORBIDDEN);
        }

        List<UserRoleDO> userRoleDOs = userRoleDao.listByUserId(userDO.getUserId());
        List<Long> roleIds = userRoleDOs.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());
        List<RoleMenuDO> roleMenuDOs = roleMenuDao.listByRoleIds(roleIds);
        List<Long> menuIds = roleMenuDOs.stream().map(RoleMenuDO::getMenuId).distinct().collect(Collectors.toList());

        List<String> permissions = Collections.emptyList();
        if (!CollectionUtils.isEmpty(menuIds)) {
            List<MenuDO> menuDOs = menuDao.listByIds(menuIds);
            permissions = menuDOs.stream().filter(e -> !Objects.equals(e.getMenuType(), DIR)).map(MenuDO::getPermission).filter(StringUtils::hasText).collect(Collectors.toList());
        }

        // 响应userDetails用于登录校验
        LoginUserDetails loginUserDetails = new LoginUserDetails();
        loginUserDetails.setUserDO(userDO);
        loginUserDetails.setAccountUserDO(accountUserDO);
        loginUserDetails.setPermissions(permissions);
        loginUserDetails.setSessionId(IdUtil.randomUUID());

        return loginUserDetails;
    }
}
