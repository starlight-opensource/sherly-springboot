package org.oswh.sherly.controller.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.controller.user.enums.GenderEnum;

import java.util.Date;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/6/21
 */
@Data
public class UserSelfRespDTO {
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

    /** 用户头像 */
    @Schema(description = "用户头像")
    private String avatar;

    /** 用户邮箱 */
    @Schema(description = "用户邮箱")
    private String email;

    /** 性别 */
    @Schema(description = "性别")
    private GenderEnum gender;

    /** 性别 */
    @Schema(description = "性别")
    private String genderStr;

    /** 部门编号 */
    @Schema(description = "部门编号")
    private String departmentId;

    /** 部门名称 */
    @Schema(description = "部门名称")
    private String departmentName;

    /** 角色ids */
    @Schema(description = "角色ids")
    private List<String> roleIds;

    /** 角色名称列表 */
    @Schema(description = "角色名称列表")
    private List<String> roleNames;

    /** 租户名称 */
    @Schema(description = "租户名称")
    private String tenantName;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;


}
