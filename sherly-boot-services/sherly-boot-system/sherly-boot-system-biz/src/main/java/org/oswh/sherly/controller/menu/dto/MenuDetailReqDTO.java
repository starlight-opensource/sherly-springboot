package org.oswh.sherly.controller.menu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class MenuDetailReqDTO {

    /** 菜单id */
    @NotBlank
    @Schema(description = "菜单id")
    private String menuId;
}
