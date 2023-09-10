package org.oswh.sherly.controller.log;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.log.dto.OperationLogDeleteReqDTO;
import org.oswh.sherly.controller.log.dto.OperationLogPageReqDTO;
import org.oswh.sherly.controller.log.dto.OperationLogPageRespDTO;
import org.oswh.sherly.controller.log.dto.OperationLogRespDTO;
import org.oswh.sherly.other.log.annotation.SherlyLog;
import org.oswh.sherly.other.log.service.OperationLogManager;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
@RestController
@RequestMapping("/operation_log")
@Tag(name = "操作日志相关")
@Validated
public class OperationLogController {

    @Resource
    private OperationLogManager operationLogManager;

    @GetMapping("/list_page")
    @PreAuthorize("hasAnyAuthority('operation_log:list_page')")
    @Operation(summary = "操作日志分页")
    @SherlyLog(noRecord = true)
    public Result<PageResult<OperationLogPageRespDTO>> listPage(@ParameterObject OperationLogPageReqDTO dto) {
        return Result.success(operationLogManager.listPage(dto));
    }

    @GetMapping("/get_one")
    @PreAuthorize("hasAnyAuthority('operation_log:get_one')")
    @Operation(summary = "操作日志详情")
    @SherlyLog(noRecord = true)
    public Result<OperationLogRespDTO> getOne(@ParameterObject OperationLogDeleteReqDTO dto) {
        return Result.success(operationLogManager.getOne(dto));
    }

    @PostMapping("/remove_all")
    @PreAuthorize("hasAnyAuthority('operation_log:remove_all')")
    @Operation(summary = "操作日志清空")
    public Result<?> removeAll() {
        operationLogManager.removeAll();
        return Result.success();
    }
}
