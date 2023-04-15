package com.guzi.sherly.admin.role.dto;

import com.guzi.sherly.common.model.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 谷子毅
 * @date 2022/4/7
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RolePageReqDTO extends PageQuery {
    /** 角色名称 */
    @Schema(description = "角色名称")
    private String roleName;
}
