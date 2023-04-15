package com.guzi.sherly.modules.email.dto;

import com.guzi.sherly.common.enums.UsableEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/6/8
 */
@Data
public class EmailConfigRespDTO {
    /** 编号 */
    @Schema(description = "编号")
    private Long id;

    /** 邮件服务器SMTP地址 */
    @Schema(description = "邮件服务器SMTP地址")
    private String host;

    /** 邮件服务器SMTP端口 */
    @Schema(description = "邮件服务器SMTP端口")
    private String port;

    /** 发件人名称 */
    @Schema(description = "发件人名称")
    private String senderUser;

    /** 密码 */
    @Schema(description = "密码")
    private String password;

    /** 发件人邮箱 */
    @Schema(description = "发件人邮箱")
    private String senderEmail;

    /** ssl启用状态 */
    @Schema(description = "ssl启用状态")
    private UsableEnum sslFlag;

    /** startTLS启用状态 */
    @Schema(description = "startTLS启用状态")
    private UsableEnum startTlsFlag;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;
}
