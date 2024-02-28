package org.oswh.sherly.controller.log.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.controller.log.enums.LoginResultEnum;
import org.oswh.sherly.controller.log.enums.LoginTypeEnum;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/7/15
 */
@Data
public class LoginLogPageRespDTO {
    /** 日志编号 */
    @Schema(description = "日志编号")
    private String logId;

    /** 登录账号 */
    @Schema(description = "登录账号")
    private String username;

    /** 登录方式 */
    @Schema(description = "登录方式")
    private LoginTypeEnum type;

    /** 请求ip */
    @Schema(description = "请求ip")
    private String ip;

    /** 请求地址 */
    @Schema(description = "请求地址")
    private String address;

    /** 请求系统 */
    @Schema(description = "请求系统")
    private String os;

    /** 请求浏览器 */
    @Schema(description = "请求浏览器")
    private String browser;

    /** 登录结果 */
    @Schema(description = "登录结果")
    private LoginResultEnum result;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;
}
