package org.oswh.sherly.controller.oss;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.oss.dto.*;
import org.oswh.sherly.service.oss.OssConfigService;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * @author 谷子毅
 * @date 2022/6/24
 */
@RestController
@RequestMapping("/oss_config")
@Tag(name = "对象存储配置相关")
@Validated
public class OssConfigController {

    @Resource
    private OssConfigService ossConfigService;


    @GetMapping("/list_page")
    @PreAuthorize("hasAnyAuthority('oss_config:list_page')")
    @Operation(summary = "对象存储配置分页")
    public Result<PageResult<OssConfigPageRespDTO>> listPage(@ParameterObject OssConfigPageReqDTO dto) {
        return Result.success(ossConfigService.listPage(dto));
    }

    @GetMapping("/get_one")
    @PreAuthorize("hasAnyAuthority('oss_config:get_one')")
    @Operation(summary = "对象存储配置详情")
    public Result<OssConfigRespDTO> getOne(@ParameterObject OssConfigDetailReqDTO dto) {
        return Result.success(ossConfigService.getOne(dto));
    }

    @PostMapping("/enable_one")
    @PreAuthorize("hasAnyAuthority('oss_config:enable_one')")
    @Operation(summary = "对象存储配置激活")
    public Result<?> enableOne(@RequestBody OssConfigEnableReqDTO dto) {
        ossConfigService.enableOne(dto);
        return Result.success();
    }

    @PostMapping("/save_one")
    @PreAuthorize("hasAnyAuthority('oss_config:save_one')")
    @Operation(summary = "对象存储配置新增")
    public Result<?> saveOne(@RequestBody @Valid OssConfigInsertReqDTO dto) {
        ossConfigService.saveOne(dto);
        return Result.success();
    }

    @PostMapping("/update_one")
    @PreAuthorize("hasAnyAuthority('oss_config:update_one')")
    @Operation(summary = "对象存储配置更新")
    public Result updateOne(@RequestBody @Valid OssConfigUpdateReqDTO dto) {
        ossConfigService.updateOne(dto);
        return Result.success();
    }

    @PostMapping("/remove_one")
    @PreAuthorize("hasAnyAuthority('oss_config:remove_one')")
    @Operation(summary = "对象存储配置删除")
    public Result removeOne(@RequestParam OssConfigDeleteReqDTO dto) {
        ossConfigService.removeOne(dto);
        return Result.success();
    }
}
