package org.oswh.sherly.controller.log.dto;

import cn.hutool.core.date.DatePattern;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.PageQuery;
import org.oswh.sherly.controller.log.enums.LoginResultEnum;
import org.oswh.sherly.controller.log.enums.LoginTypeEnum;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/7/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class LoginLogPageReqDTO extends PageQuery {

    /** 登录账号 */
    @Schema(description = "登录账号")
    private String username;

    /** 登录方式 */
    @Schema(description = "登录方式")
    private LoginTypeEnum type;

    /** 登录结果 */
    @Schema(description = "登录结果")
    private LoginResultEnum result;

    /** 开始时间 */
    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date beginTime;

    /** 结束时间 */
    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date endTime;
}
