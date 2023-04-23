package org.oswh.sherly.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.BaseModel;

/**
 * @author 谷子毅
 * @date 2022/3/17
 */

@Data
@TableName("sys_user_role")
@EqualsAndHashCode(callSuper = true)
public class UserRoleDO extends BaseModel {
    /** 编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /** 用户编号 */
    private String userId;

    /** 角色编号 */
    private String roleId;
}
