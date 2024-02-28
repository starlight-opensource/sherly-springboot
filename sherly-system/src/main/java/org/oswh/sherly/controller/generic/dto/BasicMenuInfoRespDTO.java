package org.oswh.sherly.controller.generic.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/4/5
 */
@Data
public class BasicMenuInfoRespDTO {
    /** 菜单编号 */
    @Schema(description = "菜单编号")
    private String menuId;

    /** 菜单名称 */
    @Schema(description = "菜单名称")
    private String menuName;

    /** 路由地址 */
    @Schema(description = "路由地址")
    private String path;

    /** 菜单图标 */
    @Schema(description = "菜单图标")
    private String icon;

    /** 子菜单列表 */
    @Schema(description = "子菜单列表")
    private List<BasicMenuInfoRespDTO> children;
}
