package cn.starlightsoftware.sherly.controller.admin.auth.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2024/5/7
 */
@Data
public class LoginRespVO {

    @Schema(description = "访问令牌")
    private String token;

}
