package org.oswh.sherly.controller.useronline.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/7/13
 */
@Data
public class UserOnlineSelectRespDTO {
    /** 用户编号 */
    @Schema(description = "用户编号")
    private String userId;

    /** 手机号 */
    @Schema(description = "手机号")
    private String phone;

    /** 登录租户代码 */
    @Schema(description = "登录租户代码")
    private String loginTenantCode;

    /** 昵称 */
    @Schema(description = "昵称")
    private String nickname;

    /** 姓名 */
    @Schema(description = "姓名")
    private String realName;

    @Schema(description = "登录时间")
    private Date loginTime;

    /** 登录ip */
    @Schema(description = "登录ip")
    private String ip;

    /** 登录地址 */
    @Schema(description = "登录地址")
    private String address;

    /** 登录系统 */
    @Schema(description = "登录系统")
    private String os;

    /** 登录浏览器 */
    @Schema(description = "登录浏览器")
    private String browser;

    /** 会话编号 */
    @Schema(description = "会话编号")
    private String sessionId;
}
