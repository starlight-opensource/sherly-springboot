package org.oswh.sherly.controller.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.controller.user.enums.GenderEnum;

import java.util.Date;

/**
 * @author 付东辉
 * @date 2022/4/9
 */
@Data
public class UserPageRespDTO {
    /** 用户编号 */
    @Schema(description = "用户编号")
    private String userId;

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

    /** 性别 */
    @Schema(description = "性别")
    private GenderEnum gender;

    /** 部门名称 */
    @Schema(description = "部门名称")
    private String departmentName;

    /** 部门编号 */
    @Schema(description = "部门编号")
    private String departmentId;

    /** 可用性 */
    @Schema(description = "可用性")
    private UsableEnum usable;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;
}
