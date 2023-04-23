package org.oswh.sherly.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.BaseModel;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Data
@TableName("ge_tenant_package")
@EqualsAndHashCode(callSuper = true)
public class TenantPackageDO extends BaseModel {

    /** 租户套餐编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String tenantPackageId;

    /** 租户套餐名称 */
    private String tenantPackageName;

    /** 描述 */
    private String description;

    /** 可用性 */
    private UsableEnum usable;
}
