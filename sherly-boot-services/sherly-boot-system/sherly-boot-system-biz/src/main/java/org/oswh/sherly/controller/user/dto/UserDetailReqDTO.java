package org.oswh.sherly.controller.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UserDetailReqDTO {

    /** 用户id */
    @Schema(description = "用户id")
    @NotNull
    private String userId;
}
