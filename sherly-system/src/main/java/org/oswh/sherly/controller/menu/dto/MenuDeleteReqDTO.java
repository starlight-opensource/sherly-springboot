package org.oswh.sherly.controller.menu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author 谷子毅
 * @date 2023/9/8
 */
@Data
public class MenuDeleteReqDTO {

    /** 菜单编号 */
    @Schema(description = "菜单编号")
    @NotBlank
    private String menuId;
}
