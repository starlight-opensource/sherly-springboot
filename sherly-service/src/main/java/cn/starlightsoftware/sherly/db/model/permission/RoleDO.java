package cn.starlightsoftware.sherly.db.model.permission;

import cn.starlightsoftware.sherly.model.BaseTenantDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author 谷子毅
 */
@Data
@TableName("sys_role")
public class RoleDO extends BaseTenantDO {

    /** 角色编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String roleId;

    /** 角色名称 */
    private String roleName;

    /** 角色代码 */
    private String roleCode;

    /** 描述 */
    private String description;

}
