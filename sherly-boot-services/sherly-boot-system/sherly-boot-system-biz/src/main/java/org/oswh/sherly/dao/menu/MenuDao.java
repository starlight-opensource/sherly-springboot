package org.oswh.sherly.dao.menu;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.mapper.menu.MenuMapper;
import org.oswh.sherly.model.MenuDO;
import org.springframework.stereotype.Service;

/**
 * @author 谷子毅
 * @date 2022/3/25
 */
@Service
public class MenuDao extends SherlyServiceImpl<MenuMapper, MenuDO> {

    /**
     * 根据菜单id查询子菜单数量
     * @param menuId
     * @return
     */
    public Long countChildrenByMenuId(Long menuId) {
        LambdaQueryWrapper<MenuDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MenuDO::getParentId, menuId);
        return this.count(wrapper);
    }

    /**
     * 菜单清空
     */
    public void removeAll() {
        this.baseMapper.removeAll();
    }
}
