package cn.starlightsoftware.sherly.db.model.user;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import cn.starlightsoftware.sherly.enums.GenderEnum;
import cn.starlightsoftware.sherly.enums.UsableEnum;
import cn.starlightsoftware.sherly.model.BaseModel;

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

    /** 可用性 */
    private UsableEnum usable;

    /** 密码 */
    private String password;


}
