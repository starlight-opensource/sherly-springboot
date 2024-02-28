package org.oswh.sherly.controller.user.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2022/7/11
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserSelectRespDTO {
    /** 用户编号 */
    @Schema(description = "用户编号")
    private String userId;

    /** 姓名 */
    @Schema(description = "姓名")
    private String realName;

    /** 手机号 */
    @Schema(description = "手机号")
    private String phone;

    /** 用户邮箱 */
    @Schema(description = "用户邮箱")
    private String email;
}
