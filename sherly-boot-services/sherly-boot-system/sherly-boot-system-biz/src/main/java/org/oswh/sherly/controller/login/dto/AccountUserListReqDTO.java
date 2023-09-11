package org.oswh.sherly.controller.login.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class AccountUserListReqDTO {

    /** 手机号码 */
    @NotNull
    @Schema(description = "手机号码")
    private String phone;
}
