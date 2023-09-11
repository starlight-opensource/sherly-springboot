package org.oswh.sherly.controller.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class TenantDetailReqDTO {

    /** 租户包id */
    @Schema(description = "租户包id")
    @NotNull
    private String tenantPackageId;
}
