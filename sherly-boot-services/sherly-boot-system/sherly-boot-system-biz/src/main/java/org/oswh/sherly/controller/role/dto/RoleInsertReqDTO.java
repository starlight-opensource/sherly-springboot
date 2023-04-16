package org.oswh.sherly.controller.role.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author 付东辉
 * @date 2022/3/26
 */
@Data
public class RoleInsertReqDTO {
    /** 角色名称 */
    @Schema(description = "角色名称")
    @NotBlank
    private String roleName;

    /** 描述 */
    @Schema(description = "描述")
    private String description;
}
