package org.oswh.sherly.controller.admin.auth;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.controller.admin.auth.vo.LoginReqVO;
import org.oswh.sherly.controller.admin.auth.vo.LoginRespVO;
import org.oswh.sherly.model.Result;
import org.oswh.sherly.service.auth.AuthService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static org.oswh.sherly.model.Result.success;

/**
 * @author 谷子毅
 * @date 2024/5/7
 */
@Validated
@Tag(name = "认证")
@RestController
@RequestMapping("/system/auth")
public class AuthController {

    @Resource
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "账号密码登录")
    public Result<LoginRespVO> login(@Valid @RequestBody LoginReqVO reqVO) {
        return success(authService.login(reqVO));
    }

}
