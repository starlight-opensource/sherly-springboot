package org.oswh.sherly.controller.quartz;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskInsertReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskPageReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskPageRespDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskUpdateReqDTO;
import org.oswh.sherly.manager.quartz.ScheduleTaskManager;
import org.oswh.sherly.other.log.annotation.SherlyLog;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author 谷子毅
 * @date 2022/12/5
 */
@RestController
@RequestMapping("/api/schedule_task")
@Tag(name = "定时任务相关")
@Validated
public class ScheduleTaskController {

    @Resource
    private ScheduleTaskManager scheduleTaskManager;

    @GetMapping("/list_page")
    @Operation(summary = "定时任务分页")
    public Result<PageResult<ScheduleTaskPageRespDTO>> list(ScheduleTaskPageReqDTO dto) {
        return Result.success(scheduleTaskManager.listPage(dto));
    }

    @PostMapping("/save_one")
    @Operation(summary = "定时任务新增")
    public Result<?> saveOne(@RequestBody ScheduleTaskInsertReqDTO dto) {
        scheduleTaskManager.saveOne(dto);
        return Result.success();
    }

    @GetMapping("/run_once")
    @Operation(summary = "定时任务执行一次")
    @SherlyLog(noRecord = true)
    public Result<?> runOnce(@RequestParam String scheduleTaskId) {
        scheduleTaskManager.runOnce(scheduleTaskId);
        return Result.success();
    }

    @DeleteMapping("/remove_one")
    @Operation(summary = "定时任务删除")
    public Result<?> removeOne(@RequestParam String scheduleTaskId) {
        scheduleTaskManager.removeOne(scheduleTaskId);
        return Result.success();
    }

    @PutMapping("/update_one")
    @Operation(summary = "定时任务更新")
    public Result<?> updateOne(@RequestBody ScheduleTaskUpdateReqDTO dto) {
        scheduleTaskManager.updateOne(dto);
        return Result.success();
    }

    @PutMapping("/enable_one")
    @Operation(summary = "定时任务禁用/启用")
    public Result<?> enableOne(@RequestParam String scheduleTaskId, @RequestParam UsableEnum enable) {
        scheduleTaskManager.enableOne(scheduleTaskId, enable);
        return Result.success();
    }

}
