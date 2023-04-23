package org.oswh.sherly.controller.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/3/27
 */
@Data
public class TenantPageRespDTO {
    /** 租户编号 */
    @Schema(description = "租户编号")
    private String tenantId;

    /** 租户代码 */
    @Schema(description = "租户代码")
    private String tenantCode;

    /** 租户名称 */
    @Schema(description = "租户名称")
    private String tenantName;

    /** 联系人 */
    @Schema(description = "联系人")
    private String contactUser;

    /** 联系电话 */
    @Schema(description = "联系电话")
    private String contactPhone;

    /** 过期时间 */
    @Schema(description = "过期时间")
    private Date expireTime;

    /** 用户上限 */
    @Schema(description = "用户上限")
    private Long userLimit;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;
}
