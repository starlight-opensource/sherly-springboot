package org.oswh.sherly.controller.useronline.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2022/5/25
 */
@Data
public class UserOnlineSelectReqDTO {

    /** 手机号 */
    @Schema(description = "手机号")
    private String phone;
}
