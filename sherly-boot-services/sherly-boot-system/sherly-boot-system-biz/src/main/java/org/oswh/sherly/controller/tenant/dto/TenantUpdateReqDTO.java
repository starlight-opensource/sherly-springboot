package org.oswh.sherly.controller.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/3/27
 */
@Data
public class TenantUpdateReqDTO {
    /** 租户编号 */
    @Schema(description = "租户编号")
    @NotNull
    private String tenantId;

    /** 过期时间 */
    @Schema(description = "过期时间")
    @NotNull
    private Date expireTime;

    /** 用户上限 */
    @Schema(description = "用户上限")
    @NotNull
    private Long userLimit;
}
