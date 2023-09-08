package org.oswh.sherly.controller.tenant;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.tenant.dto.*;
import org.oswh.sherly.service.tenant.TenantPackageService;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@RestController
@RequestMapping("/api/tenant_package")
@Tag(name = "租户套餐相关")
@Validated
public class TenantPackageController {

    @Resource
    private TenantPackageService tenantPackageService;

    @GetMapping("/list_page")
    @Operation(summary = "租户套餐分页")
    public Result<PageResult<TenantPackagePageRespDTO>> listPage(@ParameterObject TenantPackagePageReqDTO dto) {
        return Result.success(tenantPackageService.listPage(dto));
    }

    @PostMapping("/save_one")
    @Operation(summary = "租户套餐新增")
    public Result<?> saveOne(@RequestBody @Valid TenantPackageInsertReqDTO dto) {
        tenantPackageService.saveOne(dto);
        return Result.success();
    }

    @DeleteMapping("/remove_one")
    @Operation(summary = "租户套餐删除")
    public Result<?> removeOne(@RequestParam String tenantPackageId) {
        tenantPackageService.removeOne(tenantPackageId);
        return Result.success();
    }

    @PutMapping("/update_one")
    @Operation(summary = "租户套餐更新")
    public Result<?> updateOne(@RequestBody @Valid TenantPackageUpdateReqDTO dto) {
        tenantPackageService.updateOne(dto);
        return Result.success();
    }

    @GetMapping("/list_all")
    @Operation(summary = "租户套餐查询")
    public Result<List<TenantPackageSelectRespDTO>> listAll(@ParameterObject TenantPackageSelectReqDTO dto) {
        return Result.success(tenantPackageService.listAll(dto));
    }

    @GetMapping("/get_one")
    @Operation(summary = "租户套餐菜单详情")
    public Result<TenantPackageRespDTO> getOne(@RequestParam String tenantPackageId) {
        return Result.success(tenantPackageService.getOne(tenantPackageId));
    }

    @PutMapping("/usable")
    @Operation(summary = "租户套餐可用性")
    public Result<?> usable(@RequestParam String tenantPackageId, @RequestParam UsableEnum usable) {
        tenantPackageService.usable(tenantPackageId, usable);
        return Result.success();
    }
}
