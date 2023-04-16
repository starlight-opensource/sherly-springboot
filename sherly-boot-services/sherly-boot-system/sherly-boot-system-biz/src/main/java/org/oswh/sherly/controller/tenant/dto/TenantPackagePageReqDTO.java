package org.oswh.sherly.controller.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.PageQuery;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TenantPackagePageReqDTO extends PageQuery {

    /** 租户套餐名称 */
    @Schema(description = "租户套餐名称")
    private String tenantPackageName;

}
