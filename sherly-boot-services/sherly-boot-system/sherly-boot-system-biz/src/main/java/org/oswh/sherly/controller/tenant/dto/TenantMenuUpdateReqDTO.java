package org.oswh.sherly.controller.tenant.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/7/20
 */
@Data
public class TenantMenuUpdateReqDTO {

    /** 租户编号 */
    @NotNull
    private String tenantId;

    /** 菜单ids */
    private List<String> menuIds;
}
