package org.oswh.sherly.controller.email.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/6/8
 */
@Data
public class EmailSendReqDTO {
    /** 收件人邮箱 */
    @Schema(description = "收件人邮箱")
    @NotEmpty
    private List<String> tos;

    /** 主题 */
    @Schema(description = "主题")
    @NotBlank
    private String subject;

    /** 正文 */
    @Schema(description = "正文")
    @NotBlank
    private String content;
}
