package org.oswh.sherly.controller.role.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/4/7
 */
@Data
public class RoleRespDTO {
    /** 角色编号 */
    @Schema(description = "角色编号")
    private String roleId;

    /** 角色名称 */
    @Schema(description = "角色名称")
    private String roleName;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 菜单ids */
    @Schema(description = "菜单ids")
    private List<String> menuIds;
}
