package com.guzi.upr.controller;

import com.guzi.upr.model.Result;
import com.guzi.upr.model.dto.*;
import com.guzi.upr.model.vo.ExceptionPageVo;
import com.guzi.upr.model.vo.ModelPageVo;
import com.guzi.upr.model.vo.ModelVo;
import com.guzi.upr.service.ExceptionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exception")
@Api(tags = "异常相关")
public class ExceptionController {

    @Autowired
    private ExceptionService exceptionService;

    @PostMapping("/selectModels")
    @ApiOperation(value = "查询所有模块", notes = "查询")
    public Result<List<ModelVo>> selectModels(){
        return Result.success(exceptionService.getAllModelPageVo());
    }


    @PostMapping("/selectModelByPage")
    @ApiOperation(value = "模糊查询模块", notes = "查询")
    public Result<List<ModelPageVo>> selectModelByPage(@RequestBody ModelPageDTO modelPageDTO){
        return Result.success(exceptionService.getSysExceptionList(modelPageDTO));
    }

    @PostMapping("/saveModel")
    @ApiOperation(value = "添加模块", notes = "添加")
    public Result addModel(@RequestBody ModelInsertDTO modelInsertDTO){
        if(exceptionService.saveModel(modelInsertDTO)){
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    @PostMapping("/updateModel")
    @ApiOperation(value = "更新模块", notes = "更新")
    public Result updateModel(@RequestBody ModelUpdataDTO modelUpdataDTO){
        if(exceptionService.modifyModel(modelUpdataDTO)){
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    @PostMapping("/removeModel/{id}")
    @ApiOperation(value = "删除模块", notes = "删除")
    public Result removeModel(@PathVariable Integer id){
        if(exceptionService.delModel(id)){
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    @PostMapping("/selectByTid/{tid}")
    @ApiOperation(value = "查询所属模块异常", notes = "查询")
    public Result<List<ExceptionPageVo>> selectExceptionByTid(@PathVariable Integer tid){
        return Result.success(exceptionService.getAllException(tid));
    }

    @PostMapping("/saveException")
    @ApiOperation(value = "添加异常", notes = "添加")
    public Result addException(@RequestBody ExceptionInsertDTO exceptionInsertDTO){
        if(exceptionService.saveException(exceptionInsertDTO)){
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    @PostMapping("/removeException/{code}")
    @ApiOperation(value = "删除异常", notes = "删除")
    public Result removeException(@PathVariable String code){
        if(exceptionService.removeException(code)){
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    @PostMapping("/selectExceptionByPage")
    @ApiOperation(value = "模糊查询异常", notes = "查询")
    public Result<List<ExceptionPageVo>> selectModelByPage(@RequestBody ExceptionPageDTO exceptionPageDTO){
        return Result.success(exceptionService.getSysExceptionListByPage(exceptionPageDTO));
    }

    @PostMapping("/updateException")
    @ApiOperation(value = "更新异常", notes = "更新")
    public Result updateException(@RequestBody ExceptionUpdateDTO exceptionUpdateDTO){
        if(exceptionService.modifyException(exceptionUpdateDTO)){
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }


}
