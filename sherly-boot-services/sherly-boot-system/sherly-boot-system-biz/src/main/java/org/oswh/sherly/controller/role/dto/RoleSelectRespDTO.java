package org.oswh.sherly.controller.role.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2022/4/17
 */
@Data
public class RoleSelectRespDTO {

    /** 角色编号 */
    @Schema(description = "角色编号")
    private String roleId;

    /** 角色名称 */
    @Schema(description = "角色名称")
    private String roleName;

}
