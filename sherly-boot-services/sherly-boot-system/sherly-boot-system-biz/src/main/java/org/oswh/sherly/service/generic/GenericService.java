package org.oswh.sherly.service.generic;

import org.oswh.sherly.common.modules.security.util.SecurityUtil;
import org.oswh.sherly.controller.generic.dto.BasicInfoRespDTO;
import org.oswh.sherly.controller.generic.dto.BasicMenuInfoRespDTO;
import org.oswh.sherly.controller.generic.dto.BasicRoleInfoRespDTO;
import org.oswh.sherly.controller.generic.dto.BasicUserInfoRespDTO;
import org.oswh.sherly.manager.oss.OssManager;
import org.oswh.sherly.mapper.menu.MenuMapper;
import org.oswh.sherly.mapper.role.RoleMapper;
import org.oswh.sherly.mapper.role.RoleMenuMapper;
import org.oswh.sherly.mapper.tenant.TenantMapper;
import org.oswh.sherly.mapper.user.UserMapper;
import org.oswh.sherly.mapper.user.UserRoleMapper;
import org.oswh.sherly.model.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.constants.CommonConstants.ROOT_PARENT_ID;
import static org.oswh.sherly.controller.menu.enums.MenuTypeEnum.BUTTON;
import static org.oswh.sherly.controller.menu.enums.MenuTypeEnum.DIR;

/**
 * @author 谷子毅
 * @date 2022/4/5
 */
@Service
public class GenericService {

    @Resource
    private UserMapper userMapper;

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private MenuMapper menuMapper;

    @Resource
    private RoleMenuMapper roleMenuMapper;

    @Resource
    private UserRoleMapper UserRoleMapper;

    @Resource
    private TenantMapper tenantMapper;

    @Resource
    private OssManager ossManager;

    /**
     * 获取登录基本信息
     * @return
     */
    public BasicInfoRespDTO getBasicData() {
        String userId = SecurityUtil.getUserId();
        TenantDO tenantDO = tenantMapper.getByTenantCode(SecurityUtil.getTenantCode());

        // 用户信息收集
        UserDO userDO = userMapper.selectById(userId);
        BasicUserInfoRespDTO userRespDTO = new BasicUserInfoRespDTO();
        BeanUtils.copyProperties(userDO, userRespDTO);
        userRespDTO.setAvatar(ossManager.accessUrl(userRespDTO.getAvatar()));
        userRespDTO.setTenantCode(tenantDO.getTenantCode());
        userRespDTO.setTenantName(tenantDO.getTenantName());

        // 角色信息收集
        List<UserRoleDO> userRoleDOs = UserRoleMapper.listByUserId(userId);
        List<String> roleIds = userRoleDOs.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());
        List<RoleDO> roleDOs = roleMapper.selectBatchIds(roleIds);
        List<BasicRoleInfoRespDTO> roleRespDTOList = roleDOs.stream().map(e -> {
            BasicRoleInfoRespDTO basicRoleInfoRespDTO = new BasicRoleInfoRespDTO();
            BeanUtils.copyProperties(e, basicRoleInfoRespDTO);
            return basicRoleInfoRespDTO;
        }).collect(Collectors.toList());

        // 菜单信息收集
        List<RoleMenuDO> roleMenuDOs = roleMenuMapper.listByRoleIds(roleIds);
        List<String> menuIds = roleMenuDOs.stream().map(RoleMenuDO::getMenuId).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(menuIds)) {
            // 组装结果
            BasicInfoRespDTO basicInfoRespDTO = new BasicInfoRespDTO();
            basicInfoRespDTO.setBasicUserInfoRespDTO(userRespDTO);
            basicInfoRespDTO.setBasicRoleInfoRespDTO(roleRespDTOList);
            basicInfoRespDTO.setBasicMenuInfoRespDTO(Collections.emptyList());
            basicInfoRespDTO.setBasicPermissionRespDTO(Collections.emptyList());
            return basicInfoRespDTO;
        }
        List<MenuDO> menuDOs = menuMapper.selectBatchIds(menuIds);

        // 跳转相关
        List<MenuDO> jumps = menuDOs.stream().filter(e -> !Objects.equals(e.getMenuType(), BUTTON)).sorted(Comparator.comparing(MenuDO::getSort)).collect(Collectors.toList());
        // 权限相关
        List<MenuDO> permissions = menuDOs.stream().filter(e -> !Objects.equals(e.getMenuType(), DIR)).collect(Collectors.toList());

        // 跳转相关数据转换成树
        List<BasicMenuInfoRespDTO> menuRespDTOList = jumps.stream().filter(e -> Objects.equals(e.getParentId(), ROOT_PARENT_ID)).map(e -> {
            BasicMenuInfoRespDTO basicMenuInfoRespDTO = new BasicMenuInfoRespDTO();
            BeanUtils.copyProperties(e, basicMenuInfoRespDTO);
            basicMenuInfoRespDTO.setChildren(getChildren(e, jumps));
            return basicMenuInfoRespDTO;
        }).collect(Collectors.toList());

        List<String> permissionRespDTOList = permissions.stream().map(MenuDO::getPermission).collect(Collectors.toList());

        // 组装结果
        BasicInfoRespDTO basicInfoRespDTO = new BasicInfoRespDTO();
        basicInfoRespDTO.setBasicUserInfoRespDTO(userRespDTO);
        basicInfoRespDTO.setBasicRoleInfoRespDTO(roleRespDTOList);
        basicInfoRespDTO.setBasicMenuInfoRespDTO(menuRespDTOList);
        basicInfoRespDTO.setBasicPermissionRespDTO(permissionRespDTOList);

        return basicInfoRespDTO;
    }

    /**
     * 递归拼装子结点
     * @param parent
     * @param all
     * @return
     */
    private List<BasicMenuInfoRespDTO> getChildren(MenuDO parent, List<MenuDO> all) {
        return all.stream()
                .filter(e -> Objects.equals(e.getParentId(), parent.getMenuId()))
                .map(e -> {
                    BasicMenuInfoRespDTO basicMenuInfoRespDTO = new BasicMenuInfoRespDTO();
                    BeanUtils.copyProperties(e, basicMenuInfoRespDTO);
                    basicMenuInfoRespDTO.setChildren(getChildren(e, all));
                    return basicMenuInfoRespDTO;
                }).collect(Collectors.toList());
    }
}
