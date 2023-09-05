package org.oswh.sherly.model;

import com.alibaba.excel.enums.BooleanEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.enums.UsableEnum;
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

    public static final String ROOT_PARENT_ID = "0";

    /** 父菜单编号 */
    private String parentId;

    /** 菜单编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String menuId;

    /** 菜单名称 */
    private String menuName;

    /** 菜单类型 */
    private MenuTypeEnum menuType;

    /** 权限标识 */
    private String permission;

    /** 菜单路由地址 */
    private String path;

    /** 菜单图标 */
    private String icon;

    /** 菜单组件地址 */
    private String componentPath;

    /** 菜单组件名称 */
    private String componentName;

    /** 排序 */
    private Integer sort;

    /**
     * 类目状态
     * 等价理解为可用性
     */
    private UsableEnum usable;

    /**
     * 显示状态
     * 只有目录和菜单使用
     * 当设置为 true，该菜单不会展示在侧边栏，但是路由还是存在。例如说，一些独立的编辑页面 /edit/1024 等等
     */
    private BooleanEnum visible;

    /**
     * 总是显示
     * 如果为 false，当该菜单只有一个子菜单时，不展示自己，直接展示子菜单
     */
    private BooleanEnum alwaysShow;

    /**
     * 缓存状态
     * 只有目录和菜单使用，否使用 Vue 路由的 keep-alive 特性
     * 注意：如果开启缓存，则必须填写 componentName，否则无法缓存
     */
    private BooleanEnum keepAlive;
}
