package com.guzi.sherly.modules.email.dto;

import com.guzi.sherly.common.enums.UsableEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

/**
 * @author 谷子毅
 * @date 2022/6/8
 */
@Data
public class EmailConfigReqDTO {
    /** 编号 */
    @Schema(description = "编号")
    private Long id;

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
    @NotBlank
    private UsableEnum sslFlag;

    /** startTLS启用状态 */
    @Schema(description = "startTLS启用状态")
    @NotBlank
    private UsableEnum startTlsFlag;
}
