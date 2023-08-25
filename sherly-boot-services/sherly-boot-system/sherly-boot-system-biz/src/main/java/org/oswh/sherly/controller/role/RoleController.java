package org.oswh.sherly.controller.role;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.role.dto.*;
import org.oswh.sherly.service.role.RoleService;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
@RestController
@RequestMapping("/api/role")
@Tag(name = "角色相关")
@Validated
public class RoleController {

    @Resource
    private RoleService roleService;

    @GetMapping("/list_page")
    @PreAuthorize("hasAnyAuthority('role:list_page')")
    @Operation(summary = "角色分页")
    public Result<PageResult<RolePageRespDTO>> list(@ParameterObject RolePageReqDTO dto) {
        return Result.success(roleService.listPage(dto));
    }

    @GetMapping("/get_one")
    @PreAuthorize("hasAnyAuthority('role:get_one')")
    @Operation(summary = "角色详情")
    public Result<RoleRespDTO> getOne(@RequestParam String roleId) {
        return Result.success(roleService.getOne(roleId));
    }

    @PostMapping("/save_one")
    @PreAuthorize("hasAnyAuthority('role:save_one')")
    @Operation(summary = "角色新增")
    public Result<?> saveOne(@RequestBody @Valid RoleInsertReqDTO dto) {
        roleService.saveOne(dto);
        return Result.success();
    }

    @PutMapping("/update_one")
    @PreAuthorize("hasAnyAuthority('role:update_one')")
    @Operation(summary = "角色更新")
    public Result<?> updateOne(@RequestBody @Valid RoleUpdateReqDTO dto) {
        roleService.updateOne(dto);
        return Result.success();
    }

    @DeleteMapping("/remove_one")
    @PreAuthorize("hasAnyAuthority('role:remove_one')")
    @Operation(summary = "角色删除")
    public Result<?> removeOne(@RequestParam String roleId) {
        roleService.removeOne(roleId);
        return Result.success();
    }

    @GetMapping("/list_all")
    @Operation(summary = "角色查询")
    public Result<List<RoleSelectRespDTO>> listAll(RoleSelectReqDTO dto) {
        return Result.success(roleService.listAll(dto));
    }
}
