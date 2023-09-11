package org.oswh.sherly.controller.role.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class RoleDeleteReqDTO {

    /** 角色id */
    @Schema(description = "角色id")
    @NotNull
    private String roleId;
}
