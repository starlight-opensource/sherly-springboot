package org.oswh.sherly.mapper.menu;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.oswh.sherly.model.MenuDO;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/3/22
 */
@Repository
public interface MenuMapper extends BaseMapper<MenuDO> {

    /**
     * 菜单清空
     */
    @Delete("truncate table sys_menu")
    void removeAll();
}
