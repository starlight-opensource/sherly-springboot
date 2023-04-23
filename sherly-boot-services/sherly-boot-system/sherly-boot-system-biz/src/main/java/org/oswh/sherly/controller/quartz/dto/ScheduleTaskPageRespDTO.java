package org.oswh.sherly.controller.quartz.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.common.enums.UsableEnum;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/12/6
 */
@Data
public class ScheduleTaskPageRespDTO {
    /** 定时任务编号 */
    @Schema(description = "定时任务编号")
    private String scheduleTaskId;

    /** 定时任务名称 */
    @Schema(description = "定时任务名称")
    private String scheduleTaskName;

    /** 调用类及方法 */
    @Schema(description = "调用类及方法")
    private String invokeClassAndMethod;

    /** 调用参数 */
    @Schema(description = "调用参数")
    private String invokeParam;

    /** corn表达式 */
    @Schema(description = "corn表达式")
    private String cronExpression;

    /** 可用性 */
    @Schema(description = "可用性")
    private UsableEnum usable;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;
}
