package org.oswh.sherly.service.user;

import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.SneakyThrows;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.exception.BizException;
import org.oswh.sherly.common.modules.projectconfig.util.GlobalPropertiesUtil;
import org.oswh.sherly.common.modules.security.util.SecurityUtil;
import org.oswh.sherly.controller.user.dto.*;
import org.oswh.sherly.controller.user.eo.UserEO;
import org.oswh.sherly.mapper.department.DepartmentMapper;
import org.oswh.sherly.mapper.tenant.TenantMapper;
import org.oswh.sherly.mapper.user.AccountUserMapper;
import org.oswh.sherly.mapper.user.UserMapper;
import org.oswh.sherly.mapper.user.UserRoleMapper;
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
import static org.oswh.sherly.common.modules.exception.enums.AdminErrorEnum.*;
import static org.oswh.sherly.controller.user.enums.GenderEnum.MALE;
import static org.oswh.sherly.convertor.user.UserConvertor.UserConvertor;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
@Service
public class UserService {

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private UserMapper userMapper;

    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private DepartmentMapper departmentMapper;

    @Resource
    private AccountUserMapper accountUserMapper;

    @Resource
    private TenantMapper tenantMapper;

    /**
     * 用户分页
     * @param dto
     * @return
     */
    public PageResult<UserPageRespDTO> listPage(UserPageReqDTO dto) {
        // 分页查询
        IPage<UserDO> page = userMapper.listPage(dto);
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
        List<UserDO> userDOList = userMapper.selectList();
        List<DepartmentDO> departmentDOList = departmentMapper.selectList();
        Map<String, String> departmentIdMapName = departmentDOList.stream().collect(Collectors.toMap(DepartmentDO::getDepartmentId, DepartmentDO::getDepartmentName));

        List<UserEO> result = userDOList.stream().map(e -> {
            UserEO userEO = UserConvertor.convertToEO(e);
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
     * @param dto
     * @return
     */
    public UserRespDTO getOne(UserDetailReqDTO dto) {
        String userId = dto.getUserId();

        UserDO userDO = userMapper.selectById(userId);

        // 查询角色
        List<UserRoleDO> userRoleDOs = userRoleMapper.listByUserId(userId);
        List<String> roleIds = userRoleDOs.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());

        // 组装vo
        UserRespDTO vo = UserConvertor.convertToRespDTO(userDO);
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
        UserDO one = userMapper.getByPhone(phone);
        if (one != null) {
            throw new BizException(USER_REPEAT);
        }

        long userNum = userMapper.selectCount();

        // 注册用户上限校验
        TenantDO tenantDO = tenantMapper.getByTenantCode(SecurityUtil.getTenantCode());
        if (tenantDO.getUserLimit() <= userNum) {
            throw new BizException(USER_LIMIT);
        }

        // 同步用户账户信息
        AccountUserDO accountUserDO = accountUserMapper.getByPhone(phone);
        if (accountUserDO == null) {
            accountUserDO = new AccountUserDO();
            accountUserDO.setPhone(phone);
            accountUserDO.setPassword(passwordEncoder.encode(GlobalPropertiesUtil.SHERLY_PROPERTIES.getDefaultPassword()));
            accountUserDO.setTenantData(SecurityUtil.getTenantCode());
            accountUserDO.setLastLoginTenantCode(SecurityUtil.getTenantCode());
            accountUserMapper.insert(accountUserDO);
        } else {
            List<String> split = StrUtil.split(accountUserDO.getTenantData(), ",");
            split.add(SecurityUtil.getTenantCode());
            split = split.stream().filter(StrUtil::isNotBlank).collect(Collectors.toList());
            String tenantData = String.join(",", split);
            accountUserDO.setTenantData(tenantData);
            accountUserMapper.updateById(accountUserDO);
        }

        UserDO userDO = UserConvertor.convertToDO(dto);
        userDO.setUsable(ENABLE);
        userDO.setAccountUserId(accountUserDO.getAccountUserId());
        userDO.setLastLoginTime(new Date());
        userMapper.insert(userDO);

        // 保存用户角色数据
        userRoleMapper.saveUserRole(userDO.getUserId(), dto.getRoleIds());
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
        UserDO userDO = UserConvertor.convertToDO(dto);
        userMapper.updateById(userDO);

        userRoleMapper.removeUserRoleByUserId(dto.getUserId());
        userRoleMapper.saveUserRole(dto.getUserId(), dto.getRoleIds());
    }

    /**
     * 用户删除
     * @param dto
     */
    @Transactional(rollbackFor = Exception.class)
    public void removeOne(UserDeleteReqDTO dto) {
        String userId = dto.getUserId();
        if (Objects.equals(userId, "1")) {
            throw new BizException(DELETE_USER_ERROR);
        }

        UserDO userDO = userMapper.selectById(userId);
        AccountUserDO accountUserDO = accountUserMapper.getByPhone(userDO.getPhone());
        List<String> split = StrUtil.split(accountUserDO.getTenantData(), ",");
        split.remove(SecurityUtil.getTenantCode());
        String tenantCode = String.join(",", split);
        accountUserDO.setTenantData(tenantCode);
        accountUserMapper.updateById(accountUserDO);

        userMapper.deleteById(userId);
    }

    /**
     * 用户禁用/启用
     * @param userId
     */
    public void usable(String userId, UsableEnum usable) {
        if (Objects.equals(userId, "1")) {
            throw new BizException(BAN_USER_ERROR);
        }
        userMapper.usable(userId, usable);
    }

    /**
     * 用户查询
     * @param dto
     * @return
     */
    public List<UserSelectRespDTO> listAll(UserSelectReqDTO dto) {

        List<UserRoleDO> userRoleDOs = userRoleMapper.listByRoleIds(dto.getRoleIds());
        List<String> userIds = userRoleDOs.stream().map(UserRoleDO::getUserId).collect(Collectors.toList());
        dto.setUserIds(userIds);

        return userMapper.listAll(dto);
    }
}
