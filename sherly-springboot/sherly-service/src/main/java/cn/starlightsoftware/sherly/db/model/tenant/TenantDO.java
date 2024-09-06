package cn.starlightsoftware.sherly.db.model.tenant;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import cn.starlightsoftware.sherly.model.BaseModel;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2024/6/28
 */
@Data
@TableName("sys_tenant")
public class TenantDO extends BaseModel {

    /** 租户编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String tenantId;

    /** 租户代码 */
    private String tenantCode;

    /** 租户名称 */
    private String tenantName;

    /** 联系人 */
    private String contactUser;

    /** 联系电话 */
    private String contactPhone;

    /** 管理员用户账号 */
    private String adminUsername;

    /** 过期时间 */
    private Date expireTime;

}
