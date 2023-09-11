package org.oswh.sherly.controller.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class TenantListReqDTO {
    /** 租户id */
    @Schema(description = "租户id")
    @NotNull
    private String tenantId;
}
