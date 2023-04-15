package com.guzi.sherly.admin.tenant.dto;

import com.guzi.sherly.common.model.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
