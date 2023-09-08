package org.oswh.sherly.controller.quartz;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogPageReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogPageRespDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogRespDTO;
import org.oswh.sherly.manager.quartz.ScheduleTaskLogManager;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author 谷子毅
 * @date 2022/12/5
 */
@RestController
@RequestMapping("/api/schedule_task_log")
@Tag(name = "定时任务日志相关")
@Validated
public class ScheduleTaskLogController {

    @Resource
    private ScheduleTaskLogManager scheduleTaskLogManager;

    @GetMapping("/list_page")
    @Operation(summary = "定时任务日志分页")
    public Result<PageResult<ScheduleTaskLogPageRespDTO>> listPage(@ParameterObject ScheduleTaskLogPageReqDTO dto) {
        return Result.success(scheduleTaskLogManager.listPage(dto));
    }

    @GetMapping("/get_one")
    @Operation(summary = "定时任务日志详情")
    public Result<ScheduleTaskLogRespDTO> getOne(@RequestParam String scheduleTaskLogId) {
        return Result.success(scheduleTaskLogManager.getOne(scheduleTaskLogId));
    }
}
