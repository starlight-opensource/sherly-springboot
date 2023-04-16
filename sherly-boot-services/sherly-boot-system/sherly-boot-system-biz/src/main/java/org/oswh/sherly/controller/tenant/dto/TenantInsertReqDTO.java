package org.oswh.sherly.controller.tenant.dto;

import cn.hutool.core.date.DatePattern;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/3/27
 */
@Data
public class TenantInsertReqDTO {
    /** 租户代码 */
    @Schema(description = "租户代码")
    @NotBlank
    private String tenantCode;

    /** 租户名称 */
    @Schema(description = "租户名称")
    @NotBlank
    private String tenantName;

    /** 联系人 */
    @Schema(description = "联系人")
    @NotBlank
    private String contactUser;

    /** 联系电话 */
    @Schema(description = "联系电话")
    @NotBlank
    private String contactPhone;

    /** 过期时间 */
    @Schema(description = "过期时间")
    @NotNull
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date expireTime;

    /** 用户上限 */
    @Schema(description = "用户上限")
    @NotNull
    private Long userLimit;
}
