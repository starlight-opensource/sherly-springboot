package org.oswh.sherly.db.model.user;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.oswh.sherly.enums.GenderEnum;
import org.oswh.sherly.enums.UsableEnum;
import org.oswh.sherly.model.BaseModel;

/**
 * @author 谷子毅
 * @date 2024/4/25
 */
@Data
@TableName("sys_user")
public class UserDO extends BaseModel {

    /** 用户编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String userId;

    /** 昵称 */
    private String nickname;

    /** 用户账号 */
    private String username;

    /** 手机号 */
    private String phone;

    /** 头像 */
    private String avatar;

    /** 邮箱 */
    private String email;

    /** 性别 */
    private GenderEnum gender;

    /** 部门编号 */
    private String departmentId;

    /** 可用性 */
    private UsableEnum usable;

    /** 密码 */
    private String password;


}
