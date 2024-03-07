package org.oswh.sherly.service.impl;

import org.oswh.sherly.controller.dto.*;
import org.oswh.sherly.core.model.PageResult;
import org.oswh.sherly.core.modules.exception.BizException;
import org.oswh.sherly.mapper.RoleMapper;
import org.oswh.sherly.mapper.RoleMenuMapper;
import org.oswh.sherly.mapper.UserRoleMapper;
import org.oswh.sherly.model.RoleDO;
import org.oswh.sherly.model.RoleMenuDO;
import org.oswh.sherly.service.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.oswh.sherly.convertor.RoleConvertor.RoleConvertor;
import static org.oswh.sherly.core.modules.exception.enums.AdminErrorEnum.*;

/**
 * @author 谷子毅
 * @date 2024/3/7
 */
@Service
public class RoleServiceImpl implements RoleService {

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private RoleMenuMapper roleMenuMapper;

    @Resource
    private UserRoleMapper userRoleMapper;

    /**
     * 角色分页
     * @param dto
     * @return
     */
    @Override
    public PageResult<RolePageRespDTO> listPage(RolePageReqDTO dto) {
        return roleMapper.listPage(dto);
    }

    /**
     * 角色详情
     * @param roleId
     * @return
     */
    @Override
    public RoleRespDTO getOne(String roleId) {
        RoleDO roleDO = roleMapper.selectById(roleId);

        // 查询菜单
        List<RoleMenuDO> roleMenuDOs = roleMenuMapper.listByRoleId(roleId);
        List<String> menuIds = roleMenuDOs.stream().map(RoleMenuDO::getMenuId).collect(Collectors.toList());

        // 组装vo
        RoleRespDTO vo = RoleConvertor.convertToRespDTO(roleDO);
        vo.setMenuIds(menuIds);

        return vo;
    }

    /**
     * 角色新增
     * @param dto
     */
    @Override
    public void saveOne(RoleInsertReqDTO dto) {
        // 去重
        RoleDO one = roleMapper.getByRoleName(dto.getRoleName());
        if (one != null) {
            throw new BizException(ROLE_REPEAT);
        }

        RoleDO roleDO = RoleConvertor.convertToDO(dto);
        roleMapper.insert(roleDO);
    }

    /**
     * 角色更新
     * @param dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateOne(RoleUpdateReqDTO dto) {
        // 去重
        RoleDO one = roleMapper.getByRoleName(dto.getRoleName());
        // 如果待修改名称已存在且不为自身
        if (one != null && !Objects.equals(one.getRoleId(), dto.getRoleId())) {
            throw new BizException(ROLE_REPEAT);
        }

        RoleDO roleDO = RoleConvertor.convertToDO(dto);
        roleMapper.updateById(roleDO);

        // 先全部删除角色菜单数据
        roleMenuMapper.removeByRoleId(dto.getRoleId());

        // 再保存角色菜单数据
        if (!CollectionUtils.isEmpty(dto.getMenuIds())) {
            roleMenuMapper.saveRoleMenu(dto.getRoleId(), dto.getMenuIds());
        }
    }

    /**
     * 角色删除
     * @param roleId
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeOne(String roleId) {
        if (Objects.equals(roleId, 1L)) {
            throw new BizException(DELETE_ROLE_ERROR);
        }
        if (userRoleMapper.countByRoleId(roleId) > 0) {
            throw new BizException(ROLE_BOUND_USER);
        }

        roleMapper.deleteById(roleId);

        // 删除角色菜单、用户角色数据
        roleMenuMapper.removeByRoleId(roleId);
        userRoleMapper.removeUserRoleByRoleId(roleId);
    }

    /**
     * 角色查询
     * @param dto
     * @return
     */
    @Override
    public List<RoleSelectRespDTO> listAll(RoleSelectReqDTO dto) {
        return roleMapper.selectList(dto);
    }

}
