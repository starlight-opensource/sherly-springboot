package org.oswh.sherly.controller.login;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.login.dto.AccountUserListReqDTO;
import org.oswh.sherly.controller.login.dto.LoginReqDTO;
import org.oswh.sherly.controller.login.dto.LoginRespDTO;
import org.oswh.sherly.controller.login.dto.LoginTenantRespDTO;
import org.oswh.sherly.other.log.annotation.SherlyLog;
import org.oswh.sherly.service.login.LoginService;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
@RestController
@Tag(name = "登录相关")
@Validated
public class LoginController {

    @Resource
    private LoginService loginService;

    @PostMapping("/login")
    @Operation(summary = "登录")
    @SherlyLog(noRecord = true)
    public Result<LoginRespDTO> login(@RequestBody @Valid LoginReqDTO dto, HttpServletRequest request) {
        return Result.success(loginService.login(dto, request));
    }

    @GetMapping("/logout")
    @Operation(summary = "登出")
    @SherlyLog(noRecord = true)
    public Result<?> logout() {
        loginService.logout();
        return Result.success();
    }

    @GetMapping("/available_list")
    @Operation(summary = "可用租户列表")
    @SherlyLog(noRecord = true)
    public Result<List<LoginTenantRespDTO>> availableList(@ParameterObject AccountUserListReqDTO dto) {
        return Result.success(loginService.availableList(dto));
    }

    @PostMapping("/available_list_check")
    @Operation(summary = "可用租户列表")
    @SherlyLog(noRecord = true)
    public Result<List<LoginTenantRespDTO>> availableListCheck(@RequestBody LoginReqDTO dto) {
        return Result.success(loginService.availableListCheck(dto));
    }

    @PostMapping("/login_change")
    @Operation(summary = "切换登录租户")
    public Result<?> loginChange(@RequestParam String tenantCode, HttpServletRequest request) {
        loginService.loginChange(tenantCode, request);
        return Result.success();
    }
}
