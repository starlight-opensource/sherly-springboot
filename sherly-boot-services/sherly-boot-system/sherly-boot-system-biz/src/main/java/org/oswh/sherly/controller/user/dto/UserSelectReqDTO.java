package org.oswh.sherly.controller.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.controller.user.enums.GenderEnum;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/7/13
 */
@Data
public class UserSelectReqDTO {
    /** 用户ids */
    @Schema(description = "用户ids")
    private List<String> userIds;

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

    /** 角色ids */
    @Schema(description = "角色ids")
    private List<String> roleIds;

    /** 可用性 */
    @Schema(description = "可用性")
    private GenderEnum usable;

    /** 查询字段 */
    @Schema(description = "查询字段")
    private String query;
}
