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
@TableName("sys_role")
public class RoleDO extends BaseModel {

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
