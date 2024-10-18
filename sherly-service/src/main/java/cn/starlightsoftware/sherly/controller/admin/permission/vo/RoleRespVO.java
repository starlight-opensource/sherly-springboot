package cn.starlightsoftware.sherly.controller.admin.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2024/4/28
 */
@Data
public class RoleRespVO {

    @Schema(description = "角色编号")
    private String roleId;

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "角色代码")
    private String roleCode;

    @Schema(description = "描述")
    private String description;

}
