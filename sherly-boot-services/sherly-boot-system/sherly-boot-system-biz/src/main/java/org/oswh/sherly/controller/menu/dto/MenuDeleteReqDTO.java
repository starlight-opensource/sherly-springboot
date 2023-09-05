package org.oswh.sherly.controller.menu.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class MenuDeleteReqDTO {
    /** 菜单编号 */
    @Schema(description = "菜单编号")
    private String menuId;
}
