package com.guzi.sherly.controller;

import com.guzi.sherly.admin.department.dto.DepartmentInsertReqDTO;
import com.guzi.sherly.admin.department.dto.DepartmentRespDTO;
import com.guzi.sherly.admin.department.dto.DepartmentUpdateReqDTO;
import com.guzi.sherly.common.model.Result;
import com.guzi.sherly.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @author 周孟凡
 * @date 2022/3/30
 */
@RestController
@RequestMapping("/api/department")
@Tag(name = "部门相关")
@Validated
public class DepartmentController {

    @Resource
    private DepartmentService departmentService;

    @GetMapping("/list_tree")
    @Operation(summary = "查询部门树")
    public Result<List<DepartmentRespDTO>> listTree() {
        return Result.success(departmentService.listTree());
    }

    @PostMapping("/save_one")
    @PreAuthorize("hasAnyAuthority('department:save_one')")
    @Operation(summary = "部门新增")
    public Result<?> saveOne(@RequestBody @Valid DepartmentInsertReqDTO dto) {
        departmentService.saveOne(dto);
        return Result.success();
    }

    @PutMapping("/update_one")
    @PreAuthorize("hasAnyAuthority('department:update_one')")
    @Operation(summary = "部门更新")
    public Result<?> updateOne(@RequestBody @Valid DepartmentUpdateReqDTO dto) {
        departmentService.updateOne(dto);
        return Result.success();
    }

    @DeleteMapping("/remove_one")
    @PreAuthorize("hasAnyAuthority('department:remove_one')")
    @Operation(summary = "部门删除")
    public Result<?> removeOne(@RequestParam Long departmentId) {
        departmentService.removeOne(departmentId);
        return Result.success();
    }
}
