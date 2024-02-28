package org.oswh.sherly.controller.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.controller.user.enums.GenderEnum;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;

/**
 * @author 谷子毅
 * @date 2022/6/22
 */
@Data
public class UserSelfUpdateReqDTO {

    /** 昵称 */
    @Schema(description = "昵称")
    private String nickname;

    /** 用户邮箱 */
    @Schema(description = "用户邮箱")
    @Email
    private String email;

    /** 性别 */
    @Schema(description = "性别")
    @NotNull
    private GenderEnum gender;
}
