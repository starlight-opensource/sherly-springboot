package org.oswh.sherly.controller.quartz.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.common.enums.LogTypeEnum;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/12/27
 */
@Data
public class ScheduleTaskLogPageRespDTO {
    /** 定时任务日志编号 */
    @Schema(description = "定时任务日志编号")
    private String scheduleTaskLogId;

    /** 调用类及方法 */
    @Schema(description = "调用类及方法")
    private String invokeClassAndMethod;

    /** 调用参数 */
    @Schema(description = "调用参数")
    private String invokeParam;

    /** 日志类型 */
    @Schema(description = "日志类型")
    private LogTypeEnum type;

    /** 耗时 */
    @Schema(description = "耗时")
    private Long duration;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;
}
