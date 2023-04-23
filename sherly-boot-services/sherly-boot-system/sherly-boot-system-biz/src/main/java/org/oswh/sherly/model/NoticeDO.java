package org.oswh.sherly.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.SimpleBaseModel;
import org.oswh.sherly.controller.notice.enums.NoticeStatusEnum;
import org.oswh.sherly.controller.notice.enums.NoticeTypeEnum;

/**
 * @author 谷子毅
 * @date 2022/12/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_notice")
public class NoticeDO extends SimpleBaseModel {
    /** 消息编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String noticeId;

    /** 消息类型 */
    private NoticeTypeEnum noticeType;

    /** 关联用户编号 */
    private String noticeUserId;

    /** 消息标题 */
    private String noticeTitle;

    /** 消息内容 */
    private String noticeText;

    /** 状态 */
    private NoticeStatusEnum noticeStatus;
}
