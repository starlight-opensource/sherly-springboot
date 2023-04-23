package org.oswh.sherly.controller.role.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author 付东辉
 * @date 2022/3/26
 */
@Data
public class RoleUpdateReqDTO {
    /** 角色编号 */
    @Schema(description = "角色编号")
    @NotNull
    private String roleId;

    /** 角色名称 */
    @Schema(description = "角色名称")
    @NotBlank
    private String roleName;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 菜单ids */
    @Schema(description = "菜单ids")
    private List<String> menuIds;

}
