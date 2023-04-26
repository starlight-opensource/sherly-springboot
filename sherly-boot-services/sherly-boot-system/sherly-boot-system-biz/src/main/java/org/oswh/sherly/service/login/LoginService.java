package org.oswh.sherly.service.login;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.servlet.ServletUtil;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import org.oswh.sherly.common.constants.RedisKey;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.modules.exception.BizException;
import org.oswh.sherly.common.modules.projectconfig.util.GlobalPropertiesUtil;
import org.oswh.sherly.common.modules.security.model.SecurityModel;
import org.oswh.sherly.common.modules.security.util.SecurityUtil;
import org.oswh.sherly.common.util.IpUtil;
import org.oswh.sherly.common.util.JwtUtil;
import org.oswh.sherly.controller.login.dto.LoginReqDTO;
import org.oswh.sherly.controller.login.dto.LoginRespDTO;
import org.oswh.sherly.controller.login.dto.LoginTenantRespDTO;
import org.oswh.sherly.manager.log.LoginLogManager;
import org.oswh.sherly.mapper.menu.MenuMapper;
import org.oswh.sherly.mapper.role.RoleMenuMapper;
import org.oswh.sherly.mapper.tenant.TenantMapper;
import org.oswh.sherly.mapper.user.AccountUserMapper;
import org.oswh.sherly.mapper.user.UserMapper;
import org.oswh.sherly.mapper.user.UserRoleMapper;
import org.oswh.sherly.model.*;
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

import static org.oswh.sherly.common.modules.exception.enums.AdminErrorEnum.*;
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
    private UserMapper userMapper;

    @Resource
    private AccountUserMapper accountUserMapper;

    @Resource
    private TenantMapper tenantMapper;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private LoginLogManager loginLogManager;

    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private MenuMapper menuMapper;

    @Resource
    private RoleMenuMapper roleMenuMapper;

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

        try {
            securityModel = this.authenticate(dto.getPhone(), dto.getPassword());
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

        this.updateCache(securityModel, request);

        // 获取sessionId作为token内容
        String sessionId = securityModel.getSessionId();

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
            TenantDO tenantDO = tenantMapper.getByTenantCode(dto.getTenantCode());
            // 如果租户不存在
            if (tenantDO == null) {
                throw new BizException(TENANT_MISS);
            }

            // 如果在选择租户下无该账号
            AccountUserDO accountUserDO = accountUserMapper.getByPhone(dto.getPhone());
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
            accountUserMapper.updateById(accountUserDO);
        }
    }

    /**
     * 更新用户登录信息
     * @param securityModel
     * @param request
     */
    private void updateUser(SecurityModel securityModel, HttpServletRequest request) {
        String ip = ServletUtil.getClientIP(request);
        userMapper.updateLoginMsg(securityModel.getUserId(), ip);
    }

    /**
     * 登出
     */
    public void logout() {
        redisTemplate.delete(RedisKey.SESSION_ID + SecurityUtil.getSessionId());
        redisTemplate.delete(RedisKey.USER_ONLINE + SecurityUtil.getSessionId());
    }

    /**
     * 可用租户列表
     * @param phone
     * @return
     */
    public List<LoginTenantRespDTO> availableList(String phone) {

        AccountUserDO accountUserDO = accountUserMapper.getByPhone(phone);
        List<String> tenantCodes = StrUtil.split(accountUserDO.getTenantData(), ",");
        List<TenantDO> tenantDOs = tenantMapper.listAvailableByTenantCodes(tenantCodes);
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

        SecurityModel securityModel = new SecurityModel();
        securityModel.setTenantCode(GlobalPropertiesUtil.SHERLY_PROPERTIES.getDefaultDb());
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(securityModel, null));
        AccountUserDO accountUserDO = accountUserMapper.getByPhone(phone);
        accountUserDO.setLastLoginTenantCode(tenantCode);
        accountUserMapper.updateById(accountUserDO);

        securityModel = this.loadUserByPhone(phone);
        this.updateCache(securityModel, request);
    }

    public void updateCache(SecurityModel securityModel, HttpServletRequest request) {
        // redis缓存登录用户信息

        UserOnline userOnline = new UserOnline();
        userOnline.setUserId(securityModel.getUserId());
        userOnline.setPhone(securityModel.getPhone());
        userOnline.setLoginTenantCode(securityModel.getTenantCode());
        userOnline.setNickname(securityModel.getNickname());
        userOnline.setRealName(securityModel.getRealName());
        userOnline.setLoginTime(new Date());
        String ip = ServletUtil.getClientIP(request);
        String userAgent = request.getHeader("User-Agent");
        UserAgent agent = UserAgentUtil.parse(userAgent);
        if (userAgent != null) {
            userOnline.setOs(agent.getOs().toString());
            userOnline.setBrowser(agent.getBrowser().toString());
        }
        userOnline.setIp(ip);
        userOnline.setAddress(IpUtil.getAddress(userOnline.getIp()));

        // 权限信息更新到redis
        redisTemplate.opsForValue().set(RedisKey.SESSION_ID + securityModel.getSessionId(), securityModel, 6, TimeUnit.HOURS);
        redisTemplate.opsForValue().set(RedisKey.USER_ONLINE + securityModel.getSessionId(), securityModel, 6, TimeUnit.HOURS);

        // 更新用户信息
        this.updateUser(securityModel, request);
    }

    /**
     * 可用租户列表
     * @param dto
     * @return
     */
    public List<LoginTenantRespDTO> availableListCheck(LoginReqDTO dto) {
        AccountUserDO accountUserDO = accountUserMapper.getByPhone(dto.getPhone());
        if (accountUserDO == null) {
            throw new BizException(NO_REGISTER);
        }
        if (!passwordEncoder.matches(dto.getPassword(), accountUserDO.getPassword())) {
            throw new BizException(ERR_USR_PWD);
        }
        List<String> tenantCodes = StrUtil.split(accountUserDO.getTenantData(), ",");
        List<TenantDO> tenantDOs = tenantMapper.listAvailableByTenantCodes(tenantCodes);

        if (CollectionUtils.isEmpty(tenantDOs)) {
            throw new BizException(NO_TENANT);
        }

        return tenantDOs.stream().map(e -> {
            LoginTenantRespDTO vo = new LoginTenantRespDTO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).collect(Collectors.toList());
    }

    public SecurityModel authenticate(String phone, String password) {
        SecurityModel securityModel = this.loadUserByPhone(phone);

        if (passwordEncoder.matches(password, securityModel.getPassword())) {
            return securityModel;
        } else {
            throw new BizException(ERR_USR_PWD);
        }
    }

    public SecurityModel loadUserByPhone(String phone) {
        // 查询用户账户信息
        AccountUserDO accountUserDO = accountUserMapper.getByPhone(phone);
        if (accountUserDO == null) {
            throw new BizException(NO_REGISTER);
        }

        // 租户过期校验
        String lastLoginTenantCode = accountUserDO.getLastLoginTenantCode();
        TenantDO tenantDO = tenantMapper.getByTenantCode(lastLoginTenantCode);
        if (tenantDO.getExpireTime().getTime() <= System.currentTimeMillis()) {
            throw new BizException(TENANT_EXPIRED, tenantDO.getTenantName());
        }

        SecurityUtil.setOperateTenantCode(accountUserDO.getLastLoginTenantCode());

        // 根据查询参数查询用户信息
        UserDO userDO = userMapper.getByPhone(phone);

        if (userDO.getUsable() == UsableEnum.DISABLE) {
            throw new BizException(FORBIDDEN);
        }

        List<UserRoleDO> userRoleDOs = userRoleMapper.listByUserId(userDO.getUserId());
        List<String> roleIds = userRoleDOs.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());
        List<RoleMenuDO> roleMenuDOs = roleMenuMapper.listByRoleIds(roleIds);
        List<String> menuIds = roleMenuDOs.stream().map(RoleMenuDO::getMenuId).distinct().collect(Collectors.toList());

        List<String> permissions = Collections.emptyList();
        if (!CollectionUtils.isEmpty(menuIds)) {
            List<MenuDO> menuDOs = menuMapper.selectBatchIds(menuIds);
            permissions = menuDOs.stream().filter(e -> !Objects.equals(e.getMenuType(), DIR)).map(MenuDO::getPermission).filter(StringUtils::hasText).collect(Collectors.toList());
        }

        // 响应SecurityModel用于登录校验
        SecurityModel securityModel = new SecurityModel();
        securityModel.setUserId(userDO.getUserId());
        securityModel.setPhone(accountUserDO.getPhone());
        securityModel.setPassword(accountUserDO.getPassword());
        securityModel.setTenantCode(accountUserDO.getLastLoginTenantCode());
        securityModel.setOperateTenantCode(accountUserDO.getLastLoginTenantCode());
        securityModel.setNickname(userDO.getNickname());
        securityModel.setRealName(userDO.getRealName());
        securityModel.setSessionId(IdUtil.getSnowflakeNextIdStr());
        securityModel.setPermissions(permissions);

        return securityModel;
    }
}
