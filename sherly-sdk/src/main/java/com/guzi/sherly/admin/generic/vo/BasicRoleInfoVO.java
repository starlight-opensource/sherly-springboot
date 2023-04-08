package com.guzi.sherly.admin.generic.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2022/4/6
 */
@Data
public class BasicRoleInfoVO {
    /** 角色编号 */
    @Schema(description = "角色编号")
    private Long roleId;

    /** 角色名称 */
    @Schema(description = "角色名称")
    private String roleName;
}
