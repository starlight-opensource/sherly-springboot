package com.guzi.sherly.service;

import com.guzi.sherly.admin.generic.dto.BasicInfoRespDTO;
import com.guzi.sherly.admin.generic.dto.BasicMenuInfoRespDTO;
import com.guzi.sherly.admin.generic.dto.BasicRoleInfoRespDTO;
import com.guzi.sherly.admin.generic.dto.BasicUserInfoRespDTO;
import com.guzi.sherly.admin.menu.dao.MenuDao;
import com.guzi.sherly.admin.menu.model.MenuDO;
import com.guzi.sherly.admin.role.dao.RoleDao;
import com.guzi.sherly.admin.role.dao.RoleMenuDao;
import com.guzi.sherly.admin.role.model.RoleDO;
import com.guzi.sherly.admin.role.model.RoleMenuDO;
import com.guzi.sherly.admin.tenant.dao.TenantDao;
import com.guzi.sherly.admin.tenant.model.TenantDO;
import com.guzi.sherly.admin.user.dao.UserDao;
import com.guzi.sherly.admin.user.dao.UserRoleDao;
import com.guzi.sherly.admin.user.model.UserDO;
import com.guzi.sherly.admin.user.model.UserRoleDO;
import com.guzi.sherly.manager.OssManager;
import com.guzi.sherly.modules.security.util.SecurityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.guzi.sherly.admin.menu.enums.MenuTypeEnum.BUTTON;
import static com.guzi.sherly.admin.menu.enums.MenuTypeEnum.DIR;
import static com.guzi.sherly.common.contants.CommonConstants.ROOT_PARENT_ID;

/**
 * @author 谷子毅
 * @date 2022/4/5
 */
@Service
public class GenericService {

    @Resource
    private UserDao userDao;

    @Resource
    private RoleDao roleDao;

    @Resource
    private MenuDao menuDao;

    @Resource
    private RoleMenuDao roleMenuDao;

    @Resource
    private UserRoleDao userRoleDao;

    @Resource
    private TenantDao tenantDao;

    @Resource
    private OssManager ossManager;

    /**
     * 获取登录基本信息
     * @return
     */
    public BasicInfoRespDTO getBasicData() {
        Long userId = SecurityUtil.getUserId();
        TenantDO tenantDO = tenantDao.getByTenantCode(SecurityUtil.getTenantCode());

        // 用户信息收集
        UserDO userDO = userDao.getById(userId);
        BasicUserInfoRespDTO userRespDTO = new BasicUserInfoRespDTO();
        BeanUtils.copyProperties(userDO, userRespDTO);
        userRespDTO.setAvatar(ossManager.accessUrl(userRespDTO.getAvatar()));
        userRespDTO.setTenantCode(tenantDO.getTenantCode());
        userRespDTO.setTenantName(tenantDO.getTenantName());

        // 角色信息收集
        List<UserRoleDO> userRoleDOs = userRoleDao.listByUserId(userId);
        List<Long> roleIds = userRoleDOs.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());
        List<RoleDO> roleDOs = roleDao.listByIds(roleIds);
        List<BasicRoleInfoRespDTO> roleRespDTOList = roleDOs.stream().map(e -> {
            BasicRoleInfoRespDTO basicRoleInfoRespDTO = new BasicRoleInfoRespDTO();
            BeanUtils.copyProperties(e, basicRoleInfoRespDTO);
            return basicRoleInfoRespDTO;
        }).collect(Collectors.toList());

        // 菜单信息收集
        List<RoleMenuDO> roleMenuDOs = roleMenuDao.listByRoleIds(roleIds);
        List<Long> menuIds = roleMenuDOs.stream().map(RoleMenuDO::getMenuId).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(menuIds)) {
            // 组装结果
            BasicInfoRespDTO basicInfoRespDTO = new BasicInfoRespDTO();
            basicInfoRespDTO.setBasicUserInfoRespDTO(userRespDTO);
            basicInfoRespDTO.setBasicRoleInfoRespDTO(roleRespDTOList);
            basicInfoRespDTO.setBasicMenuInfoRespDTO(Collections.emptyList());
            basicInfoRespDTO.setBasicPermissionRespDTO(Collections.emptyList());
            return basicInfoRespDTO;
        }
        List<MenuDO> menuDOs = menuDao.listByIds(menuIds);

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
