package org.oswh.sherly.controller.menu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.controller.menu.enums.MenuTypeEnum;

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

    /** 菜单类型 */
    @Schema(description = "菜单类型")
    private MenuTypeEnum menuType;

    /** 权限 */
    @Schema(description = "权限")
    private String permission;

    /** 菜单名称 */
    @Schema(description = "菜单名称")
    private String menuName;

    /** 父菜单编号 */
    @Schema(description = "父菜单编号")
    private String parentId;

    /** 菜单路径 */
    @Schema(description = "菜单路径")
    private String path;

    /** 菜单图标 */
    @Schema(description = "菜单图标")
    private String icon;

    /** 排序 */
    @Schema(description = "排序")
    private Integer sort;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;

    /** 类目状态 */
    @Schema(description = "类目状态")
    private UsableEnum usable;

    private List<MenuRespDTO> children;
}
