package com.guzi.sherly.controller;

import com.guzi.sherly.admin.tenant.dto.TenantPackageInsertDTO;
import com.guzi.sherly.admin.tenant.dto.TenantPackagePageDTO;
import com.guzi.sherly.admin.tenant.dto.TenantPackageSelectDTO;
import com.guzi.sherly.admin.tenant.dto.TenantPackageUpdateDTO;
import com.guzi.sherly.admin.tenant.vo.TenantPackagePageVO;
import com.guzi.sherly.admin.tenant.vo.TenantPackageSelectVO;
import com.guzi.sherly.admin.tenant.vo.TenantPackageVO;
import com.guzi.sherly.common.enums.UsableEnum;
import com.guzi.sherly.common.model.PageResult;
import com.guzi.sherly.common.model.Result;
import com.guzi.sherly.service.TenantPackageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
    public Result<PageResult<TenantPackagePageVO>> listPage(TenantPackagePageDTO dto) {
        return Result.success(tenantPackageService.listPage(dto));
    }

    @PostMapping("/save_one")
    @Operation(summary = "租户套餐新增")
    public Result saveOne(@RequestBody @Valid TenantPackageInsertDTO dto) {
        tenantPackageService.saveOne(dto);
        return Result.success();
    }

    @DeleteMapping("/remove_one")
    @Operation(summary = "租户套餐删除")
    public Result removeOne(@RequestParam Long tenantPackageId) {
        tenantPackageService.removeOne(tenantPackageId);
        return Result.success();
    }

    @PutMapping("/update_one")
    @Operation(summary = "租户套餐更新")
    public Result updateOne(@RequestBody @Valid TenantPackageUpdateDTO dto) {
        tenantPackageService.updateOne(dto);
        return Result.success();
    }

    @GetMapping("/list_all")
    @Operation(summary = "租户套餐查询")
    public Result<List<TenantPackageSelectVO>> listAll(TenantPackageSelectDTO dto) {
        return Result.success(tenantPackageService.listAll(dto));
    }

    @GetMapping("/get_one")
    @Operation(summary = "租户套餐菜单详情")
    public Result<TenantPackageVO> getOne(@RequestParam Long tenantPackageId) {
        return Result.success(tenantPackageService.getOne(tenantPackageId));
    }

    @PutMapping("/usable")
    @Operation(summary = "租户套餐可用性")
    public Result usable(@RequestParam Long tenantPackageId, @RequestParam UsableEnum usable) {
        tenantPackageService.usable(tenantPackageId, usable);
        return Result.success();
    }
}
