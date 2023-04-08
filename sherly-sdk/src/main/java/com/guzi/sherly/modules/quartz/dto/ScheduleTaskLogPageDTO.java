package com.guzi.sherly.modules.quartz.dto;

import com.guzi.sherly.common.model.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 谷子毅
 * @date 2022/12/27
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ScheduleTaskLogPageDTO extends PageQuery {
    /** 定时任务编号 */
    @Schema(description = "定时任务编号")
    private Integer scheduleTaskId;
}
