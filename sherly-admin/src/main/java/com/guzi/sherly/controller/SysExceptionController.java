package com.guzi.sherly.controller;

import com.guzi.sherly.model.PageResult;
import com.guzi.sherly.model.Result;
import com.guzi.sherly.model.dto.*;
import com.guzi.sherly.model.vo.ExceptionVO;
import com.guzi.sherly.service.SysExceptionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sysException")
@Api(tags = "异常相关")
public class SysExceptionController {

    @Autowired
    private SysExceptionService sysExceptionService;

    @GetMapping("/list_Page")
    @ApiOperation(value = "模块异常分页")
    public Result<PageResult<Object>> listlPage(ModelExceptionPageDTO dto) {
        return Result.success(sysExceptionService.listPage(dto));
    }

    @PostMapping("/save_one")
    @ApiOperation("模块异常新增")
    public Result saveOne(@RequestBody(required = false) ModelExceptionInsertDTO dto) {
        sysExceptionService.saveOne(dto.getModelInsertDTO(), dto.getExceptionInsertDTO());
        return Result.success();
    }

    @DeleteMapping("remove_one")
    @ApiOperation("模块异常删除")
    public Result removeOne(@RequestParam Long modelId) {
        sysExceptionService.removeOne(modelId);
        return Result.success();
    }

    @GetMapping("/list_exception")
    @ApiOperation(value = "异常详情")
    public Result<List<ExceptionVO>> listException(@RequestParam Long modelId) {
        return Result.success(sysExceptionService.listException(modelId));
    }

    @PutMapping("/update_one")
    @ApiOperation("模块异常更新")
    public Result updateOne(@RequestBody(required = false) ModelExceptionUpdateDTO dto) {
        sysExceptionService.updateOne(dto.getModelUpdateDTO(), dto.getExceptionUpdateDTO());
        return Result.success();
    }


//    @GetMapping("/list_model")
//    @ApiOperation("模块列表")
//    public Result<List<ModelVO>> listModel(){
//        return Result.success(sysExceptionService.listModelAll());
//    }
//
//    @GetMapping("/list_modelPage")
//    @ApiOperation(value = "模块分页")
//    public Result<PageResult<ModelVO>> listModelPage(ModelPageDTO dto) {
//        return Result.success(sysExceptionService.listModelPage(dto));
//    }
//
//    @GetMapping("/list_exceptionPage")
//    @ApiOperation(value = "异常分页")
//    public Result<PageResult<ExceptionVO>> listExceptionPage(ExceptionPageDTO dto) {
//        return Result.success(sysExceptionService.listExceptionPage(dto));
//    }
//
//    @GetMapping("/list_exception")
//    @ApiOperation(value = "异常列表")
//    public Result<List<ExceptionVO>> listException(@RequestParam Long modelId) {
//        return Result.success(sysExceptionService.listException(modelId));
//    }
//
//    @PostMapping("/save_model")
//    @ApiOperation("模块新增")
//    public Result saveModel(@RequestBody ModelInsertDTO dto) {
//        sysExceptionService.saveModel(dto);
//        return Result.success();
//    }
//
//    @PostMapping("/update_model")
//    @ApiOperation("模块更新")
//    public Result updateModel(@RequestBody ModelUpdateDTO dto) {
//        sysExceptionService.updateModel(dto);
//        return Result.success();
//    }
//
//    @PostMapping("/save_exception")
//    @ApiOperation("异常新增")
//    public Result saveException(@RequestBody ExceptionInsertDTO dto) {
//        sysExceptionService.saveException(dto);
//        return Result.success();
//    }
//
//    @PostMapping("/update_exception")
//    @ApiOperation("异常更新")
//    public Result updateException(@RequestBody ExceptionUpdateDTO dto) {
//        sysExceptionService.updateException(dto);
//        return Result.success();
//    }
//
//    @PostMapping("/remove_exception")
//    @ApiOperation("异常删除")
//    public Result removeException(@RequestParam Long sysExceptionId) {
//        sysExceptionService.removeException(sysExceptionId);
//        return Result.success();
//    }
//
//    @PostMapping("/remove_model")
//    @ApiOperation("模块删除")
//    public Result removeModel(@RequestParam Long modelId) {
//        sysExceptionService.removeModel(modelId);
//        return Result.success();
//    }
}
