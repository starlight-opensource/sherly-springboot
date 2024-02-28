package org.oswh.sherly.controller.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.controller.user.enums.GenderEnum;

import java.util.List;

/**
 * @author 付东辉
 * @date 2022/4/9 0:57
 */
@Data
public class UserRespDTO {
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

    /** 部门编号 */
    @Schema(description = "部门编号")
    private String departmentId;

    /** 角色ids */
    @Schema(description = "角色ids")
    private List<String> roleIds;
}
