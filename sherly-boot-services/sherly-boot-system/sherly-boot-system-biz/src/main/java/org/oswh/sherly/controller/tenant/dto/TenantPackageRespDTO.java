package org.oswh.sherly.controller.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class TenantPackageRespDTO {
    /** 租户套餐编号 */
    @Schema(description = "租户套餐编号")
    private String tenantPackageId;

    /** 租户套餐名称 */
    @Schema(description = "租户套餐名称")
    private String tenantPackageName;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 菜单ids */
    @Schema(description = "菜单ids")
    private List<String> menuIds;
}
