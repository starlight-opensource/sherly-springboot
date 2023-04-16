package org.oswh.sherly.controller.login.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2022/7/30
 */
@Data
public class LoginTenantRespDTO {
    /** 租户代码 */
    @Schema(description = "租户代码")
    private String tenantCode;

    /** 租户名称 */
    @Schema(description = "租户名称")
    private String tenantName;
}
