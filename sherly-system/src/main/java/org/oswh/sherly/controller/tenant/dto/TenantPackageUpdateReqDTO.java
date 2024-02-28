package org.oswh.sherly.controller.tenant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Data
public class TenantPackageUpdateReqDTO {
    /** 租户套餐编号 */
    @Schema(description = "租户套餐编号")
    @NotNull
    private String tenantPackageId;

    /** 租户套餐名称 */
    @Schema(description = "租户套餐名称")
    @NotBlank
    private String tenantPackageName;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 菜单ids */
    @Schema(description = "菜单ids")
    private List<String> menuIds;
}
