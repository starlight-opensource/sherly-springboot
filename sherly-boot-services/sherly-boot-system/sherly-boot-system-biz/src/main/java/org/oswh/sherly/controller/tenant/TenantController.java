package org.oswh.sherly.controller.tenant;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.tenant.dto.*;
import org.oswh.sherly.service.tenant.TenantService;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/22
 */
@RestController
@RequestMapping("/tenant")
@Tag(name = "租户相关")
@Validated
public class TenantController {

    @Resource
    private TenantService tenantService;

    @GetMapping("/list_page")
    @PreAuthorize("hasAnyAuthority('tenant:list_page')")
    @Operation(summary = "租户分页")
    public Result<PageResult<TenantPageRespDTO>> listPage(@ParameterObject TenantPageReqDTO dto) {
        return Result.success(tenantService.listPage(dto));
    }


    @PostMapping("/save_one")
    @PreAuthorize("hasAnyAuthority('tenant:save_one')")
    @Operation(summary = "租户新增")
    public Result<?> saveOne(@RequestBody @Valid TenantInsertReqDTO dto) {
        tenantService.saveOne(dto);
        return Result.success();
    }

    @PostMapping("/update_one")
    @PreAuthorize("hasAnyAuthority('tenant:update_one')")
    @Operation(summary = "租户更新")
    public Result<?> updateOne(@RequestBody @Valid TenantUpdateReqDTO dto) {
        tenantService.updateOne(dto);
        return Result.success();
    }

    @PostMapping("/remove_one")
    @PreAuthorize("hasAnyAuthority('tenant:remove_one')")
    @Operation(summary = "租户删除")
    public Result<?> removeOne(@RequestBody TenantDeleteReqDTO dto) {
        tenantService.removeOne(dto);
        return Result.success();
    }

    @PostMapping("/update_menu")
    @PreAuthorize("hasAnyAuthority('tenant:update_menu')")
    @Operation(summary = "租户菜单更新")
    public Result<?> updateMenu(@RequestBody @Valid TenantMenuUpdateReqDTO dto) {
        tenantService.updateMenu(dto);
        return Result.success();
    }

    @GetMapping("/list_menu")
    @PreAuthorize("hasAnyAuthority('tenant:list_menu')")
    @Operation(summary = "租户菜单列表")
    public Result<List<String>> listMenu(@ParameterObject TenantListReqDTO dto) {
        return Result.success(tenantService.listMenu(dto));
    }

    @GetMapping("/list_export")
    @Operation(summary = "租户导出")
    public void listExport(HttpServletResponse response) {
        tenantService.listExport(response);
    }

}
