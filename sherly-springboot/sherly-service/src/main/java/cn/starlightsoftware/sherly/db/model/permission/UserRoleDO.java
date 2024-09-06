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
@TableName("sys_user_role")
public class UserRoleDO extends BaseModel {

    /** 编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /** 用户编号 */
    private String userId;

    /** 角色编号 */
    private String roleId;

}
