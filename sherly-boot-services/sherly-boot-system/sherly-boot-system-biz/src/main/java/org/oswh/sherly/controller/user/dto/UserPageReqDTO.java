package org.oswh.sherly.controller.user.dto;

import cn.hutool.core.date.DatePattern;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageQuery;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

/**
 * @author 付东辉
 * @date 2022/4/9
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserPageReqDTO extends PageQuery {
    /** 昵称 */
    @Schema(description = "昵称")
    private String nickname;

    /** 姓名 */
    @Schema(description = "姓名")
    private String realName;

    /** 手机号 */
    @Schema(description = "手机号")
    private String phone;

    /** 用户邮箱 */
    @Schema(description = "用户邮箱")
    private String email;

    /** 部门ids */
    @Schema(description = "部门ids")
    private List<String> departmentIds;

    /** 可用性 */
    @Schema(description = "可用性")
    private UsableEnum usable;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date beginTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date endTime;
}
