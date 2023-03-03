package com.guzi.sherly.admin.tenant.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Data
public class TenantPackageInsertDTO {

    /** 租户套餐名称 */
    @ApiModelProperty(value = "租户套餐名称")
    @NotBlank
    private String tenantPackageName;

    /** 描述 */
    @ApiModelProperty(value = "描述")
    private String description;

    /** 菜单ids */
    @ApiModelProperty(value = "菜单ids")
    private List<Long> menuIds;

}
