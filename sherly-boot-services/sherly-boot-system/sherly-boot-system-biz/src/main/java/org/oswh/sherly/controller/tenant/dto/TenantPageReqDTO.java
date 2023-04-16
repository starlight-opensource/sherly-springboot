package org.oswh.sherly.controller.tenant.dto;

import cn.hutool.core.date.DatePattern;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.PageQuery;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/3/27
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TenantPageReqDTO extends PageQuery {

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

    /** 开始过期时间 */
    @Schema(description = "开始过期时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date beginExpireTime;

    /** 结束过期时间 */
    @Schema(description = "结束过期时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date endExpireTime;

    /** 开始用户上限 */
    @Schema(description = "开始用户上限")
    private Long beginUserLimit;

    /** 结束用户上限 */
    @Schema(description = "结束用户上限")
    private Long endUserLimit;

    /** 开始时间 */
    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date beginTime;

    /** 结束时间 */
    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date endTime;
}
