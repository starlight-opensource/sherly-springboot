package cn.starlightsoftware.sherly.controller.admin.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2024/5/13
 */
@Data
public class RolePermissionUpdateReqVO {

    @Schema(description = "角色编号", example = "1")
    private String roleId;

    @Schema(description = "权限编号", example = "[\"1\", \"2\"]")
    private List<String> permissionIds;

}
