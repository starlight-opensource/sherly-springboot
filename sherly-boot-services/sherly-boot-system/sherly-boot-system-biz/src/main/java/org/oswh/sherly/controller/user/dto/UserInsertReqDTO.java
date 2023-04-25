package org.oswh.sherly.controller.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.oswh.sherly.controller.user.enums.GenderEnum;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author 付东辉
 * @date 2022/3/27
 */
@Data
public class UserInsertReqDTO {

    /** 姓名 */
    @Schema(description = "姓名" )
    @NotBlank
    private String realName;

    /** 手机号 */
    @Schema(description = "手机号")
    @NotBlank
    private String phone;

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
