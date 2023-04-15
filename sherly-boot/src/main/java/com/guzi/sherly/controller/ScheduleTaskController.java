package com.guzi.sherly.controller;

import com.guzi.sherly.common.enums.UsableEnum;
import com.guzi.sherly.common.model.PageResult;
import com.guzi.sherly.common.model.Result;
import com.guzi.sherly.manager.ScheduleTaskManager;
import com.guzi.sherly.modules.log.annotation.SherlyLog;
import com.guzi.sherly.modules.quartz.dto.ScheduleTaskInsertReqDTO;
import com.guzi.sherly.modules.quartz.dto.ScheduleTaskPageReqDTO;
import com.guzi.sherly.modules.quartz.dto.ScheduleTaskPageRespDTO;
import com.guzi.sherly.modules.quartz.dto.ScheduleTaskUpdateReqDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
    public Result<?> runOnce(@RequestParam Long scheduleTaskId) {
        scheduleTaskManager.runOnce(scheduleTaskId);
        return Result.success();
    }

    @DeleteMapping("/remove_one")
    @Operation(summary = "定时任务删除")
    public Result<?> removeOne(@RequestParam Long scheduleTaskId) {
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
    public Result<?> enableOne(@RequestParam Long scheduleTaskId, @RequestParam UsableEnum enable) {
        scheduleTaskManager.enableOne(scheduleTaskId, enable);
        return Result.success();
    }

}
