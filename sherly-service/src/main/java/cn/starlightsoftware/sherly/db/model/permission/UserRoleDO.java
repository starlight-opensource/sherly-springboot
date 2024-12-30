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
@TableName("sys_user_role")
public class UserRoleDO extends BaseTenantDO {

    /** 编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /** 用户编号 */
    private String userId;

    /** 角色编号 */
    private String roleId;

}
