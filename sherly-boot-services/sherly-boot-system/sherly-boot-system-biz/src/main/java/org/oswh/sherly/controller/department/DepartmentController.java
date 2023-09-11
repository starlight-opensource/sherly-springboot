package org.oswh.sherly.controller.department;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.department.dto.DepartmentDeleteReqDTO;
import org.oswh.sherly.controller.department.dto.DepartmentInsertReqDTO;
import org.oswh.sherly.controller.department.dto.DepartmentRespDTO;
import org.oswh.sherly.controller.department.dto.DepartmentUpdateReqDTO;
import org.oswh.sherly.service.department.DepartmentService;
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
@RequestMapping("/department")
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

    @PostMapping("/update_one")
    @PreAuthorize("hasAnyAuthority('department:update_one')")
    @Operation(summary = "部门更新")
    public Result<?> updateOne(@RequestBody @Valid DepartmentUpdateReqDTO dto) {
        departmentService.updateOne(dto);
        return Result.success();
    }

    @PostMapping("/remove_one")
    @PreAuthorize("hasAnyAuthority('department:remove_one')")
    @Operation(summary = "部门删除")
    public Result<?> removeOne(@RequestBody @Valid DepartmentDeleteReqDTO dto) {
        departmentService.removeOne(dto);
        return Result.success();
    }
}
