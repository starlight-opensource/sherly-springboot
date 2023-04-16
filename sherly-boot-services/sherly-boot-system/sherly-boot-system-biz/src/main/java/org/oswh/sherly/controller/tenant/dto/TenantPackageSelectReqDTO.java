package org.oswh.sherly.controller.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.common.enums.UsableEnum;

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
