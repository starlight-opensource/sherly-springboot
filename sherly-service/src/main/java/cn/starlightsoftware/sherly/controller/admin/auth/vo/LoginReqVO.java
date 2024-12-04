package cn.starlightsoftware.sherly.controller.admin.auth.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.NOT_REQUIRED;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

/**
 * @author 谷子毅
 */
@Data
public class LoginReqVO {

    @Schema(description = "用户名", requiredMode = REQUIRED, example = "admin")
    @NotBlank
    private String username;

    @Schema(description = "密码", requiredMode = REQUIRED ,example = "123456")
    @NotBlank
    private String password;

    @Schema(description = "租户编号，仅开启多租户功能时必传", requiredMode = NOT_REQUIRED, example = "120412")
    private String tenantId;

}
