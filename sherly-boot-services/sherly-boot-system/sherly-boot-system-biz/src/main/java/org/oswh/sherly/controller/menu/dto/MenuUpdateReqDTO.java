package org.oswh.sherly.controller.menu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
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
    @NotNull
    private String menuId;

    /** 菜单名称 */
    @Schema(description = "菜单名称")
    @NotBlank
    private String menuName;

    /** 菜单类型 */
    @Schema(description = "菜单类型")
    @NotNull
    private MenuTypeEnum menuType;

    /** 权限 */
    @Schema(description = "权限")
    private String permission;

    /** 父菜单编号 */
    @Schema(description = "父菜单编号")
    @NotNull
    private String parentId;

    /** 菜单路径  */
    @Schema(description = "菜单路径")
    private String path;

    /** 菜单图标 */
    @Schema(description = "菜单图标")
    private String icon;

    /** 排序 */
    @Schema(description = "排序")
    @NotNull
    private Integer sort;
}
