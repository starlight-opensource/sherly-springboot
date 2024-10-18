package cn.starlightsoftware.sherly.db.model.permission;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import cn.starlightsoftware.sherly.model.BaseModel;

/**
 * @author 谷子毅
 * @date 2024/4/27
 */
@Data
@TableName("sys_role_permission")
public class RolePermissionDO extends BaseModel {

    /** 编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /** 角色编号 */
    private String roleId;

    /** 权限编号 */
    private String permissionId;


}
