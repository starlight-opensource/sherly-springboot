package org.oswh.sherly.controller.role.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.PageQuery;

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
