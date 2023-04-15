package com.guzi.sherly.admin.tenant.dto;

import com.guzi.sherly.common.enums.UsableEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2022/11/16
 */
@Data
public class TenantPackageSelectReqDTO {
    /** 可用性 */
    @Schema(description = "可用性")
    private UsableEnum usable;
}
