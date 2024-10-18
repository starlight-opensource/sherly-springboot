package cn.starlightsoftware.sherly.controller.admin.user.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2024/4/26
 */
@Data
public class UserDetailReqVO {

    @Schema(description = "用户编号", example = "111111")
    private String userId;

}
