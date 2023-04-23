package org.oswh.sherly.controller.email.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.common.enums.UsableEnum;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author 谷子毅
 * @date 2022/6/8
 */
@Data
public class EmailConfigReqDTO {
    /** 编号 */
    @Schema(description = "编号")
    private String id;

    /** 邮件服务器SMTP地址 */
    @Schema(description = "邮件服务器SMTP地址")
    @NotBlank
    private String host;

    /** 邮件服务器SMTP端口 */
    @Schema(description = "邮件服务器SMTP端口")
    @NotBlank
    private String port;

    /** 发件人名称 */
    @Schema(description = "发件人名称")
    @NotBlank
    private String senderUser;

    /** 密码 */
    @Schema(description = "密码")
    private String password;

    /** 发件人邮箱 */
    @Schema(description = "发件人邮箱")
    @Email
    private String senderEmail;

    /** ssl启用状态 */
    @Schema(description = "ssl启用状态")
    @NotNull
    private UsableEnum sslFlag;

    /** startTls */
    @Schema(description = "startTls")
    @NotNull
    private UsableEnum startTlsFlag;
}
