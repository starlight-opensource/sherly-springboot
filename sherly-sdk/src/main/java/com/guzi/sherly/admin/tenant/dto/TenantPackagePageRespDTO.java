package com.guzi.sherly.admin.tenant.dto;

import com.guzi.sherly.admin.user.enums.GenderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Data
public class TenantPackagePageRespDTO {
    /** 租户套餐编号 */
    @Schema(description = "租户套餐编号")
    private Long tenantPackageId;

    /** 租户套餐名称 */
    @Schema(description = "租户套餐名称")
    private String tenantPackageName;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 可用性 */
    @Schema(description = "可用性")
    private GenderEnum usable;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;
}
