package cn.starlightsoftware.sherly.controller.admin.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 */
@Data
public class RoleDetailReqVO {

    @Schema(description = "角色编号", example = "1")
    private String roleId;

}
