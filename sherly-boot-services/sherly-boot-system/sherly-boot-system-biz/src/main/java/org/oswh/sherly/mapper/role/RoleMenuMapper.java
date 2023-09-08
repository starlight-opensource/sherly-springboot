package org.oswh.sherly.mapper.role;

import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.model.RoleMenuDO;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/22
 */
@Repository
public interface RoleMenuMapper extends SherlyMapper<RoleMenuDO> {

    /**
     * 根据角色id查询角色菜单数据
     * @param roleId
     * @return
     */
    default List<RoleMenuDO> listByRoleId(String roleId) {
        return selectList(RoleMenuDO::getRoleId, roleId);
    }

    /**
     * 根据角色id删除角色菜单数据
     * @param roleId
     */
    default void removeByRoleId(String roleId) {
        delete(new SherlyLambdaQueryWrapper<RoleMenuDO>()
                .eqIfExist(RoleMenuDO::getRoleId, roleId));
    }

    /**
     * 角色菜单新增
     * @param roleId
     * @param menuIds
     */
    default void saveRoleMenu(String roleId, Collection<String> menuIds) {
        List<RoleMenuDO> list = new ArrayList<>();
        for (String menuId : menuIds) {
            RoleMenuDO roleMenuDO = new RoleMenuDO();
            roleMenuDO.setRoleId(roleId);
            roleMenuDO.setMenuId(menuId);
            list.add(roleMenuDO);
        }
        insertBatch(list);
    }

    /**
     * 根据角色ids查询角色菜单数据
     * @param roleIds
     * @return
     */
    default List<RoleMenuDO> listByRoleIds(List<String> roleIds) {
        return selectList(RoleMenuDO::getRoleId, roleIds);
    }

    /**
     * 根据菜单id查询角色菜单数量
     * @param menuId
     * @return
     */
    default Long countByMenuId(String menuId) {
        return selectCount(RoleMenuDO::getMenuId, menuId);
    }
}
