package cn.starlightsoftware.sherly.controller.admin.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 谷子毅
 */
@Data
public class RolePermissionRespDTO {

    @Schema(description = "权限编号")
    private List<String> permissionIds;

}
