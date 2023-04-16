package org.oswh.sherly.controller.login;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.log.dto.LoginLogPageReqDTO;
import org.oswh.sherly.controller.log.dto.LoginLogPageRespDTO;
import org.oswh.sherly.manager.log.LoginLogManager;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
@RestController
@RequestMapping("/api/login_log")
@Tag(name = "登陆日志相关")
@Validated
public class LoginLogController {

    @Resource
    private LoginLogManager loginLogManager;

    @GetMapping("/list_page")
    @PreAuthorize("hasAnyAuthority('login_log:list_page')")
    @Operation(summary = "登录日志分页")
    public Result<PageResult<LoginLogPageRespDTO>> listPage(LoginLogPageReqDTO dto) {
        return Result.success(loginLogManager.listPage(dto));
    }

    @DeleteMapping("/remove_all")
    @PreAuthorize("hasAnyAuthority('login_log:remove_all')")
    @Operation(summary = "登录日志清空")
    public Result<?> removeAll() {
        loginLogManager.removeAll();
        return Result.success();
    }

}
