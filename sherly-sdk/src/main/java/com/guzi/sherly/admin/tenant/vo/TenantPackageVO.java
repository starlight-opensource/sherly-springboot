package com.guzi.sherly.admin.tenant.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class TenantPackageVO {
    /** 租户套餐编号 */
    @ApiModelProperty(value = "租户套餐编号")
    private Long tenantPackageId;

    /** 租户套餐名称 */
    @ApiModelProperty(value = "租户套餐名称")
    private String tenantPackageName;

    /** 描述 */
    @ApiModelProperty(value = "描述")
    private String description;

    /** 菜单ids */
    @ApiModelProperty(value = "菜单ids")
    private List<Long> menuIds;
}
