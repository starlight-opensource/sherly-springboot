package org.oswh.sherly.controller.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.controller.user.enums.GenderEnum;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author 付东辉
 * @date 2022/3/27
 */
@Data
public class UserUpdateReqDTO {
    /** 用户编号 */
    @Schema(description = "用户编号")
    @NotNull
    private String userId;

    /** 姓名 */
    @Schema(description = "姓名")
    @NotNull
    private String realName;

    /** 性别 */
    @Schema(description = "性别")
    @NotNull
    private GenderEnum gender;

    /** 部门编号 */
    @Schema(description = "部门编号")
    private String departmentId;

    /** 角色ids */
    @Schema(description = "角色ids")
    private List<String> roleIds;
}
