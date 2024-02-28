package org.oswh.sherly.controller.login.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
@Data
public class LoginReqDTO {

    /** 手机号 */
    @Schema(description = "手机号")
    @NotBlank
    private String phone;

    /** 密码 */
    @Schema(description = "密码")
    @NotBlank
    private String password;

    /** 租户代码 */
    @Schema(description = "租户代码")
    private String tenantCode;
}
