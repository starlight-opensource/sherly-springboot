package org.oswh.sherly.controller.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.user.dto.*;
import org.oswh.sherly.service.user.UserService;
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
 * @date 2022/3/18
 */
@RestController
@RequestMapping("/user")
@Tag(name = "用户相关")
@Validated
public class UserController {

    @Resource
    private UserService userService;

    @GetMapping("/list_page")
    @PreAuthorize("hasAnyAuthority('user:list_page')")
    @Operation(summary = "用户分页")
    public Result<PageResult<UserPageRespDTO>> listPage(@ParameterObject UserPageReqDTO dto) {
        return Result.success(userService.listPage(dto));
    }

    @GetMapping("/list_export")
    @PreAuthorize("hasAnyAuthority('user:list_export')")
    @Operation(summary = "用户导出")
    public void listExport(HttpServletResponse response) {
        userService.listExport(response);
    }

    @GetMapping("/get_one")
    @PreAuthorize("hasAnyAuthority('user:get_one')")
    @Operation(summary = "用户详情")
    public Result<UserRespDTO> getOne(@ParameterObject UserDetailReqDTO dto) {
        return Result.success(userService.getOne(dto));
    }

    @PostMapping("/usable")
    @PreAuthorize("hasAnyAuthority('user:usable')")
    @Operation(summary = "用户禁用/启用")
    public Result<?> usable(@RequestParam String userId, @RequestParam UsableEnum usable) {
        userService.usable(userId, usable);
        return Result.success();
    }

    @PostMapping("/save_one")
    @PreAuthorize("hasAnyAuthority('user:save_one')")
    @Operation(summary = "用户新增")
    public Result<?> saveOne(@RequestBody @Valid UserInsertReqDTO dto) {
        userService.saveOne(dto);
        return Result.success();
    }

    @PostMapping("/update_one")
    @PreAuthorize("hasAnyAuthority('user:update_one')")
    @Operation(summary = "用户更新")
    public Result<?> updateOne(@RequestBody @Valid UserUpdateReqDTO dto) {
        userService.updateOne(dto);
        return Result.success();
    }

    @PostMapping("/remove_one")
    @PreAuthorize("hasAnyAuthority('user:remove_one')")
    @Operation(summary = "用户删除")
    public Result<?> removeOne(@RequestBody UserDeleteReqDTO dto) {
        userService.removeOne(dto);
        return Result.success();
    }

    @GetMapping("/list_all")
    @Operation(summary = "用户查询")
    public Result<List<UserSelectRespDTO>> listAll(@ParameterObject UserSelectReqDTO dto) {
        return Result.success(userService.listAll(dto));
    }
}
