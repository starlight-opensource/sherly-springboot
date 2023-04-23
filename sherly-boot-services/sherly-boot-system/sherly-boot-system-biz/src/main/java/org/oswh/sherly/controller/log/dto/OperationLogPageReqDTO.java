package org.oswh.sherly.controller.log.dto;

import cn.hutool.core.date.DatePattern;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.enums.LogTypeEnum;
import org.oswh.sherly.common.model.PageQuery;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/7/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OperationLogPageReqDTO extends PageQuery {
    /** 日志类型 */
    @Schema(description = "日志类型")
    private LogTypeEnum type;

    /** 用户ids */
    @Schema(description = "用户ids")
    private List<String> userIds;

    /** 姓名 */
    @Schema(description = "姓名")
    private String realName;

    /** 请求方式 */
    @Schema(description = "请求方式")
    private String requestMethod;

    /** 请求uri */
    @Schema(description = "请求uri")
    private String uri;

    /** 开始耗时 */
    @Schema(description = "开始耗时")
    private Long beginDuration;

    /** 结束耗时 */
    @Schema(description = "结束耗时")
    private Long endDuration;

    /** 开始时间 */
    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date beginTime;

    /** 结束时间 */
    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date endTime;
}
