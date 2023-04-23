package org.oswh.sherly.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.BaseModel;
import org.oswh.sherly.controller.user.enums.GenderEnum;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/3/17
 */
@Data
@TableName("sys_user")
@EqualsAndHashCode(callSuper = true)
public class UserDO extends BaseModel {
    /** 用户编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String userId;

    /** 账户用户编号 */
    private String accountUserId;

    /** 昵称 */
    private String nickname;

    /** 姓名 */
    private String realName;

    /** 手机号 */
    private String phone;

    /** 用户头像 */
    private String avatar;

    /** 用户邮箱 */
    private String email;

    /** 性别 */
    private GenderEnum gender;

    /** 部门编号 */
    private String departmentId;

    /** 可用性 */
    private UsableEnum usable;

    /** 最后登录时间 */
    private Date lastLoginTime;

    /** 最后登录ip */
    private String lastLoginIp;
}
