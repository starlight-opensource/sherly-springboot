package org.oswh.sherly.controller.menu;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.menu.dto.*;
import org.oswh.sherly.service.menu.MenuService;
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
@RequestMapping("/api/menu")
@Tag(name = "菜单相关")
@Validated
public class MenuController {

    @Resource
    private MenuService menuService;

    @GetMapping("/list_tree")
    @Operation(summary = "查询菜单树")
    public Result<List<MenuRespDTO>> listTree() {
        return Result.success(menuService.listTree());
    }

    @PostMapping("/save_one")
    @PreAuthorize("hasAnyAuthority('menu:save_one')")
    @Operation(summary = "菜单新增")
    public Result<?> saveOne(@RequestBody @Valid MenuInsertReqDTO dto) {
        menuService.saveOne(dto);
        return Result.success();
    }

    @DeleteMapping("/remove_one")
    @PreAuthorize("hasAnyAuthority('menu:remove_one')")
    @Operation(summary = "菜单删除")
    public Result<?> removeOne(@RequestBody @Valid MenuDeleteReqDTO reqDTO) {
        menuService.removeOne(reqDTO);
        return Result.success();
    }

    @PutMapping("/update_one")
    @PreAuthorize("hasAnyAuthority('menu:update_one')")
    @Operation(summary = "菜单修改")
    public Result<?> updateOne(@RequestBody @Valid MenuUpdateReqDTO dto) {
        menuService.updateOne(dto);
        return Result.success();
    }

    @GetMapping("/detail")
    @Operation(summary = "菜单详情")
    public Result<?> detail(@ParameterObject MenuDetailReqDTO reqDTO) {
        return Result.success(menuService.detail(reqDTO));
    }
}
