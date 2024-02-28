package org.oswh.sherly.controller.role.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2022/7/13
 */
@Data
public class RoleSelectReqDTO {
    /** 角色编号 */
    @Schema(description = "角色编号")
    private String roleId;
}
