package org.oswh.sherly.controller.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author 谷子毅
 * @date 2022/6/22
 */
@Data
public class UserUpdatePasswordReqDTO {
    /** 旧密码 */
    @Schema(description = "旧密码")
    @NotBlank
    private String oldPassword;

    /** 新密码 */
    @Schema(description = "新密码")
    @NotBlank
    private String newPassword;
}
