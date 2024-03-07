package org.oswh.sherly.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.controller.dto.*;
import org.oswh.sherly.core.model.PageResult;
import org.oswh.sherly.core.modules.exception.BizException;
import org.oswh.sherly.core.modules.log.model.OperationLogDO;
import org.oswh.sherly.core.modules.security.util.SecurityUtil;
import org.oswh.sherly.manager.OssManager;
import org.oswh.sherly.mapper.*;
import org.oswh.sherly.model.*;
import org.oswh.sherly.service.UserSelfService;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.oswh.sherly.controller.enums.GenderEnum.MALE;
import static org.oswh.sherly.convertor.UserSelfConvertor.UserSelfConvertor;
import static org.oswh.sherly.core.modules.exception.enums.AdminErrorEnum.USER_PASSWORD_ERROR;
import static org.oswh.sherly.core.modules.exception.enums.AdminErrorEnum.USER_PASSWORD_REPEAT;

/**
 * @author 谷子毅
 * @date 2024/3/7
 */
@Service
public class UserSelfServiceImpl implements UserSelfService {
    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private UserMapper userMapper;

    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private DepartmentMapper departmentMapper;

    @Resource
    private AccountUserMapper accountUserMapper;

    @Resource
    private OperationLogMapper operationLogMapper;

    @Resource
    private OssManager ossManager;

    /**
     * 用户个人中心
     * @return
     */
    @Override
    public UserSelfRespDTO getSelf() {
        UserDO userDO = userMapper.selectById(SecurityUtil.getUserId());

        // 查询角色
        List<UserRoleDO> userRoleDOs = userRoleMapper.listByUserId(SecurityUtil.getUserId());
        List<String> roleIds = userRoleDOs.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());
        List<RoleDO> roleDOs = roleMapper.selectBatchIds(roleIds);
        List<String> roleNames = roleDOs.stream().map(RoleDO::getRoleName).collect(Collectors.toList());

        // 查询部门
        List<DepartmentDO> departmentDOList = departmentMapper.selectList();
        Map<String, String> departmentIdMapName = departmentDOList.stream().collect(Collectors.toMap(DepartmentDO::getDepartmentId, DepartmentDO::getDepartmentName));

        // 组装vo
        UserSelfRespDTO vo = UserSelfConvertor.convertToRespDTO(userDO);
        vo.setAvatar(ossManager.accessUrl(vo.getAvatar()));
        vo.setRoleIds(roleIds);
        vo.setRoleNames(roleNames);
        vo.setGenderStr(vo.getGender() == MALE ? "男" : "女");
        vo.setDepartmentName(departmentIdMapName.get(vo.getDepartmentId()));
        vo.setTenantName(SecurityUtil.getTenantCode());

        return vo;
    }

    /**
     * 用户修改密码
     * @param dto
     */
    @Override
    public void updatePassword(UserUpdatePasswordReqDTO dto) {
        if (Objects.equals(dto.getNewPassword(), dto.getOldPassword())) {
            // 新旧密码相同
            throw new BizException(USER_PASSWORD_REPEAT);
        }

        String phone = SecurityUtil.getPhone();
        AccountUserDO accountUserDO = accountUserMapper.getByPhone(phone);

        // 旧密码正确性验证
        boolean match = passwordEncoder.matches(dto.getOldPassword(), accountUserDO.getPassword());
        if (!match) {
            // 旧密码不正确
            throw new BizException(USER_PASSWORD_ERROR);
        }

        // 密码加密后存储到db
        accountUserDO.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        accountUserMapper.updateById(accountUserDO);
    }

    /**
     * 用户个人中心更新
     * @param dto
     */
    @Override
    public void updateSelf(UserSelfUpdateReqDTO dto) {
        UserDO userDO = UserSelfConvertor.convertToDO(dto);
        userDO.setUserId(SecurityUtil.getUserId());
        userMapper.updateById(userDO);
    }

    /**
     * 用户修改头像
     * @param avatarPath
     */
    @Override
    public void updateAvatar(String avatarPath) {
        UserDO userDO = new UserDO();
        userDO.setUserId(SecurityUtil.getUserId());
        userDO.setAvatar(avatarPath);
        userMapper.updateById(userDO);
    }

    /**
     * 个人中心操作日志列表
     * @param dto
     * @return
     */
    @Override
    public PageResult<OperationLogPageRespDTO> operationLogListPage(OperationLogSelfPageReqDTO dto) {
        // 设置日志操作人为当前登录用户
        OperationLogPageReqDTO operationLogPageReqDTO = new OperationLogPageReqDTO();
        BeanUtils.copyProperties(dto, operationLogPageReqDTO);
        operationLogPageReqDTO.setUserIds(Collections.singletonList(SecurityUtil.getUserId()));

        // 分页查询操作日志
        Page<OperationLogDO> page = operationLogMapper.selectPage(operationLogPageReqDTO);

        List<OperationLogPageRespDTO> result = page.getRecords().stream().map(e -> {
            OperationLogPageRespDTO vo = new OperationLogPageRespDTO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).collect(Collectors.toList());

        return PageResult.build(result, page.getTotal());
    }
}
