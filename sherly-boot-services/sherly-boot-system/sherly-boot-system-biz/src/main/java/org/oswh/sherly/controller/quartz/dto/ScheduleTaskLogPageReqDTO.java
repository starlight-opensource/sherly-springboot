package org.oswh.sherly.controller.quartz.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.PageQuery;

/**
 * @author 谷子毅
 * @date 2022/12/27
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ScheduleTaskLogPageReqDTO extends PageQuery {
    /** 定时任务编号 */
    @Schema(description = "定时任务编号")
    private String scheduleTaskId;
}
