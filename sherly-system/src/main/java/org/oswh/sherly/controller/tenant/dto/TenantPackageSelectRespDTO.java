package org.oswh.sherly.controller.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2022/11/16
 */
@Data
public class TenantPackageSelectRespDTO {
    /** 租户套餐编号 */
    @Schema(description = "租户套餐编号")
    private String tenantPackageId;

    /** 租户套餐名称 */
    @Schema(description = "租户套餐名称")
    private String tenantPackageName;
}
