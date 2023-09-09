package org.oswh.sherly.controller.menu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.controller.menu.enums.MenuTypeEnum;

import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * @author 付东辉
 * @date 2022/3/25
 */
@Data
public class MenuRespDTO {
    /** 菜单编号 */
    @Schema(description = "菜单编号")
    private String menuId;

    /** 类型 */
    @Schema(description = "菜单类型")
    private MenuTypeEnum menuType;

    /** 权限标识 */
    @Schema(description = "权限")
    private String permission;

    /** 菜单名称 */
    @Schema(description = "菜单名称")
    private String menuName;

    /** 父菜单编号 */
    @Schema(description = "父菜单编号")
    private String parentId;

    /** 组件地址 */
    private String componentPath;

    /** 组件名称 */
    private String componentName;

    /** 路由地址 */
    @Schema(description = "路由地址")
    private String path;

    /** 菜单图标 */
    @Schema(description = "菜单图标")
    private String icon;

    /** 排序 */
    @Schema(description = "排序")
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

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;

    /** 类目状态 */
    @Schema(description = "类目状态")
    private UsableEnum usable;

    private List<MenuRespDTO> children;
}
