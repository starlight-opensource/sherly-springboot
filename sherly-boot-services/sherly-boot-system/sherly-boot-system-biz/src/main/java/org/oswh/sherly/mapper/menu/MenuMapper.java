package org.oswh.sherly.mapper.menu;

import org.apache.ibatis.annotations.Delete;
import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.model.MenuDO;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/3/22
 */
@Repository
public interface MenuMapper extends SherlyMapper<MenuDO> {
    /**
     * 根据菜单id查询子菜单数量
     * @param menuId
     * @return
     */
    default Long countChildrenByMenuId(String menuId) {
        return selectCount(new SherlyLambdaQueryWrapper<MenuDO>()
                .eqIfExist(MenuDO::getParentId, menuId));
    }

    /**
     * 菜单清空
     */
    @Delete("truncate table sys_menu")
    void removeAll();



}
