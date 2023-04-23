package org.oswh.sherly.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.BaseModel;
import org.oswh.sherly.controller.menu.enums.MenuTypeEnum;

/**
 * @author 谷子毅
 * @date 2022/3/17
 */
@Data
@TableName("sys_menu")
@EqualsAndHashCode(callSuper = true)
public class MenuDO extends BaseModel {
    /** 菜单编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String menuId;

    /** 菜单名称 */
    private String menuName;

    /** 菜单类型 */
    private MenuTypeEnum menuType;

    /** 权限 */
    private String permission;

    /** 父菜单编号 */
    private String parentId;

    /** 菜单路径 */
    private String path;

    /** 菜单图标 */
    private String icon;

    /** 排序 */
    private Integer sort;
}
