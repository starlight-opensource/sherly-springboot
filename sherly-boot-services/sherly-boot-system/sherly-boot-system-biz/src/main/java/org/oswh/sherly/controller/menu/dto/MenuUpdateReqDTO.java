package org.oswh.sherly.controller.menu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.controller.menu.enums.MenuTypeEnum;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
@Data
public class MenuUpdateReqDTO {

    /** 菜单编号 */
    @Schema(description = "菜单编号")
    @NotBlank
    private String menuId;

    /** 菜单名称 */
    @Schema(description = "菜单名称")
    @NotBlank
    private String menuName;

    /** 类型 */
    @Schema(description = "菜单类型")
    @NotNull
    private MenuTypeEnum menuType;

    /** 权限标识 */
    @Schema(description = "权限")
    private String permission;

    /** 父菜单编号 */
    @Schema(description = "父菜单编号")
    @NotNull
    private String parentId;

    /** 组件地址 */
    private String componentPath;

    /** 组件名称 */
    private String componentName;

    /** 路由地址  */
    @Schema(description = "路由地址")
    private String path;

    /** 菜单图标 */
    @Schema(description = "菜单图标")
    private String icon;

    /** 排序 */
    @Schema(description = "排序")
    @NotNull
    private Integer sort;

    /**
     * 类目状态
     * 等价理解为可用性
     */
    @NotNull
    private UsableEnum usable;

    /**
     * 显示状态
     * 只有目录和菜单使用
     * 当设置为 enable，该菜单不会展示在侧边栏，但是路由还是存在。例如说，一些独立的编辑页面 /edit/1024 等等
     */
    @NotNull
    private UsableEnum visible;

    /**
     * 总是显示
     * 如果为 disable，当该菜单只有一个子菜单时，不展示自己，直接展示子菜单
     */
    @NotNull
    private UsableEnum alwaysShow;

    /**
     * 缓存状态
     * 只有目录和菜单使用，否使用 Vue 路由的 keep-alive 特性
     * 注意：如果开启缓存，则必须填写 componentName，否则无法缓存
     */
    @NotNull
    private UsableEnum keepAlive;
}
