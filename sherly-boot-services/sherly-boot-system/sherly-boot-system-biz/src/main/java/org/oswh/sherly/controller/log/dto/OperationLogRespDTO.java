package org.oswh.sherly.controller.log.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.common.enums.LogTypeEnum;

/**
 * @author 谷子毅
 * @date 2022/7/15
 */
@Data
public class OperationLogRespDTO {
    /** 日志编号 */
    @Schema(description = "日志编号")
    private String logId;

    /** 日志类型 */
    @Schema(description = "日志类型")
    private LogTypeEnum type;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 请求方式 */
    @Schema(description = "请求方式")
    private String requestMethod;

    /** 请求uri */
    @Schema(description = "请求uri")
    private String uri;

    /** 请求参数 */
    @Schema(description = "请求参数")
    private String requestParams;

    /** 请求ip */
    @Schema(description = "请求ip")
    private String ip;

    /** 请求地址 */
    @Schema(description = "请求地址")
    private String address;

    /** 请求系统 */
    @Schema(description = "请求系统")
    private String os;

    /** 请求浏览器 */
    @Schema(description = "请求浏览器")
    private String browser;

    /** 耗时 */
    @Schema(description = "耗时")
    private Long duration;

    /** 异常描述 */
    @Schema(description = "异常描述")
    private String exception;
}
