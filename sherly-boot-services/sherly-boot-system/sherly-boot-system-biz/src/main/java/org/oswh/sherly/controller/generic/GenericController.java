package org.oswh.sherly.controller.generic;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.generic.dto.BasicInfoRespDTO;
import org.oswh.sherly.service.generic.GenericService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author 谷子毅
 * @date 2022/4/5
 */
@RestController
@Tag(name = "通用控制器")
@RequestMapping("/api/generic")
@Validated
public class GenericController {

    @Resource
    private GenericService genericService;

    @GetMapping("/basic_data")
    @Operation(summary = "用户登录基本信息")
    public Result<BasicInfoRespDTO> getBasicData() {
        return Result.success(genericService.getBasicData());
    }

    @GetMapping("heart_beat")
    @Operation(summary = "心跳检测")
    public Result<?> heartBeat() {
        return Result.success();
    }
}
