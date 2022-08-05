package com.guzi.upr.controller;

import com.guzi.upr.model.Result;
import com.guzi.upr.model.dto.*;
import com.guzi.upr.model.vo.SysExceptionSelectAllVO;
import com.guzi.upr.model.vo.SysExceptionSelectVO;
import com.guzi.upr.service.SysExceptionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * @author linlong
 * @date 2022/8/4
 */
@RestController
@RequestMapping("/api/exception")
@Api(tags = "异常相关")
@Validated
public class SysExceptionController {
    @Autowired
    private  SysExceptionService sysExceptionService;

    @GetMapping("/list_all")
    @ApiOperation("全部模块异常查询")
    public Result<SysExceptionSelectAllVO> listAll(SysExceptionSelectDTO dto) {
        return Result.success(sysExceptionService.listAll(dto));
    }

    @GetMapping("/list_exception")
    @ApiOperation("指定模块异常查询")
    public Result<List<SysExceptionSelectVO>> listException(Long id) {
        return Result.success(sysExceptionService.listExceptionById(id));
    }

    @PostMapping("/save_module")
    @ApiOperation("新增模块")
    public Result saveModule(@RequestBody @Valid SysExceptionModuleInsertDTO dto) {
        sysExceptionService.saveModule(dto);
        return Result.success();
    }

    @PostMapping("/save_exception")
    @ApiOperation("新增异常")
    public Result saveException(@RequestBody @Valid SysExceptionInsertDTO dto) {
        sysExceptionService.saveException(dto);
        return Result.success();
    }

    @PutMapping("/update_module")
    @ApiOperation("更新模块")
    public Result updateModule(@RequestBody @Valid SysExceptionModuleUpdateDTO dto) {
        sysExceptionService.updateModule(dto);
        return Result.success();
    }

    @PutMapping("/update_exception")
    @ApiOperation("更新异常")
    public Result updateException(@RequestBody @Valid SysExceptionUpdateDTO dto) {
        sysExceptionService.updateException(dto);
        return Result.success();
    }

    @DeleteMapping("/remove_module")
    @ApiOperation("删除模块")
    public Result removeModule(@RequestParam Long id) {
        sysExceptionService.removeModule(id);
        return Result.success();
    }

    @DeleteMapping("/remove_exception")
    @ApiOperation("删除异常")
    public Result removeException(@RequestParam Long id) {
        sysExceptionService.removeException(id);
        return Result.success();
    }

}
