package org.oswh.sherly.service.user;

import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.SneakyThrows;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.exception.BizException;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.security.util.SecurityUtil;
import org.oswh.sherly.common.util.GlobalPropertiesUtil;
import org.oswh.sherly.controller.user.dto.*;
import org.oswh.sherly.controller.user.eo.UserEO;
import org.oswh.sherly.dao.tenant.TenantDao;
import org.oswh.sherly.dao.user.AccountUserDao;
import org.oswh.sherly.dao.user.UserDao;
import org.oswh.sherly.dao.user.UserRoleDao;
import org.oswh.sherly.mapper.department.DepartmentMapper;
import org.oswh.sherly.model.*;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.enums.UsableEnum.ENABLE;
import static org.oswh.sherly.common.exception.enums.AdminErrorEnum.*;
import static org.oswh.sherly.controller.user.enums.GenderEnum.MALE;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
@Service
public class UserService {

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private UserDao userDao;

    @Resource
    private UserRoleDao userRoleDao;

    @Resource
    private DepartmentMapper departmentMapper;

    @Resource
    private AccountUserDao accountUserDao;

    @Resource
    private TenantDao tenantDao;

    /**
     * 用户分页
     * @param dto
     * @return
     */
    public PageResult<UserPageRespDTO> listPage(UserPageReqDTO dto) {
        // 分页查询
        IPage<UserDO> page = userDao.listPage(dto);
        List<DepartmentDO> departmentDOList = departmentMapper.selectList();

        // 对象转换成vo类型
        List<UserPageRespDTO> result = page.getRecords().stream().map(e -> {
            UserPageRespDTO userPageRespDTO = new UserPageRespDTO();
            BeanUtils.copyProperties(e, userPageRespDTO);
            userPageRespDTO.setDepartmentName(departmentDOList.stream().filter(x -> Objects.equals(x.getDepartmentId(), e.getDepartmentId())).map(DepartmentDO::getDepartmentName).collect(Collectors.joining(",")));
            return userPageRespDTO;
        }).collect(Collectors.toList());

        return PageResult.build(result, page.getTotal());
    }

    /**
     * 用户导出
     * @param response
     */
    @SneakyThrows
    public void listExport(HttpServletResponse response) {
        List<UserDO> userDOList = userDao.list();
        List<DepartmentDO> departmentDOList = departmentMapper.selectList();
        Map<Long, String> departmentIdMapName = departmentDOList.stream().collect(Collectors.toMap(DepartmentDO::getDepartmentId, DepartmentDO::getDepartmentName));

        List<UserEO> result = userDOList.stream().map(e -> {
            UserEO userEO = new UserEO();
            BeanUtils.copyProperties(e, userEO);
            userEO.setUsable(e.getUsable() == ENABLE ? "启用" : "禁用");
            userEO.setDepartmentName(departmentIdMapName.get(e.getDepartmentId()));
            userEO.setGender(e.getGender() == MALE ? "男" : "女");
            return userEO;
        }).collect(Collectors.toList());

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("用户列表", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        EasyExcel.write(response.getOutputStream(), UserEO.class)
                .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                .sheet("用户列表")
                .doWrite(result);
    }

    /**
     * 用户详情
     * @param userId
     * @return
     */
    public UserRespDTO getOne(Long userId) {

        UserDO userDO = userDao.getById(userId);

        // 查询角色
        List<UserRoleDO> userRoleDOs = userRoleDao.listByUserId(userId);
        List<Long> roleIds = userRoleDOs.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());

        // 组装vo
        UserRespDTO vo = new UserRespDTO();
        BeanUtils.copyProperties(userDO, vo);
        vo.setRoleIds(roleIds);

        return vo;
    }

    /**
     * 新增用户
     * @param dto
     */
    @Transactional(rollbackFor = Exception.class)
    public void saveOne(UserInsertReqDTO dto) {
        // 去重
        String phone = dto.getPhone();
        UserDO one = userDao.getByPhone(phone);
        if (one != null) {
            throw new BizException(USER_REPEAT);
        }

        long userNum = userDao.count();

        // 注册用户上限校验
        TenantDO tenantDO = tenantDao.getByTenantCode(SecurityUtil.getTenantCode());
        if (tenantDO.getUserLimit() <= userNum) {
            throw new BizException(USER_LIMIT);
        }

        // 同步用户账户信息
        AccountUserDO accountUserDO = accountUserDao.getByPhone(phone);
        if (accountUserDO == null) {
            accountUserDO = new AccountUserDO();
            accountUserDO.setPhone(phone);
            accountUserDO.setPassword(passwordEncoder.encode(GlobalPropertiesUtil.SHERLY_PROPERTIES.getDefaultPassword()));
            accountUserDO.setTenantData(SecurityUtil.getTenantCode());
            accountUserDO.setLastLoginTenantCode(SecurityUtil.getTenantCode());
            accountUserDao.save(accountUserDO);
        } else {
            List<String> split = StrUtil.split(accountUserDO.getTenantData(), ",");
            split.add(SecurityUtil.getTenantCode());
            split = split.stream().filter(StrUtil::isNotBlank).collect(Collectors.toList());
            String tenantData = String.join(",", split);
            accountUserDO.setTenantData(tenantData);
            accountUserDao.updateById(accountUserDO);
        }

        UserDO userDO = new UserDO();
        BeanUtils.copyProperties(dto, userDO);
        userDO.setUsable(ENABLE);
        userDO.setAccountUserId(accountUserDO.getAccountUserId());
        userDO.setLastLoginTime(new Date());
        userDao.save(userDO);

        // 保存用户角色数据
        userRoleDao.saveUserRole(userDO.getUserId(), dto.getRoleIds());
    }

    /**
     * 用户更新
     * @param dto
     */
    @Transactional(rollbackFor = Exception.class)
    public void updateOne(UserUpdateReqDTO dto) {
        if (Objects.equals(dto.getUserId(), 1L)) {
            throw new BizException(UPDATE_USER_ERROR);
        }
        UserDO userDO = new UserDO();
        BeanUtils.copyProperties(dto, userDO);
        userDao.updateById(userDO);

        userRoleDao.removeUserRoleByUserId(dto.getUserId());
        userRoleDao.saveUserRole(dto.getUserId(), dto.getRoleIds());
    }

    /**
     * 用户删除
     * @param userId
     */
    @Transactional(rollbackFor = Exception.class)
    public void removeOne(Long userId) {
        if (Objects.equals(userId, 1L)) {
            throw new BizException(DELETE_USER_ERROR);
        }

        UserDO userDO = userDao.getById(userId);
        AccountUserDO accountUserDO = accountUserDao.getByPhone(userDO.getPhone());
        List<String> split = StrUtil.split(accountUserDO.getTenantData(), ",");
        split.remove(SecurityUtil.getTenantCode());
        String tenantCode = String.join(",", split);
        accountUserDO.setTenantData(tenantCode);
        accountUserDao.updateById(accountUserDO);

        userDao.removeById(userId);
    }

    /**
     * 用户禁用/启用
     * @param userId
     */
    public void usable(Long userId, UsableEnum usable) {
        if (Objects.equals(userId, 1L)) {
            throw new BizException(BAN_USER_ERROR);
        }
        userDao.usable(userId, usable);
    }

    /**
     * 用户查询
     * @param dto
     * @return
     */
    public List<UserSelectRespDTO> listAll(UserSelectReqDTO dto) {

        List<UserRoleDO> userRoleDOs = userRoleDao.listByRoleIds(dto.getRoleIds());
        List<Long> userIds = userRoleDOs.stream().map(UserRoleDO::getUserId).collect(Collectors.toList());
        dto.setUserIds(userIds);

        List<UserDO> userDOs = userDao.listAll(dto);

        return userDOs.stream().map(e -> {
            UserSelectRespDTO vo = new UserSelectRespDTO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).collect(Collectors.toList());
    }
}
