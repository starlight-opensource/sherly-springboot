package cn.starlightsoftware.sherly.controller.admin.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import cn.starlightsoftware.sherly.model.PageQuery;

/**
 * @author 谷子毅
 * @date 2024/4/28
 */
@Data
public class RolePageReqVO extends PageQuery {

    @Schema(description = "角色名称", example = "管理员")
    private String roleName;

    @Schema(description = "角色编码", example = "admin")
    private String roleCode;

}
