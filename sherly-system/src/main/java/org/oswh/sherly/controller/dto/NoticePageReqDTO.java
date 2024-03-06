package org.oswh.sherly.controller.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.controller.enums.NoticeStatusEnum;
import org.oswh.sherly.controller.enums.NoticeTypeEnum;
import org.oswh.sherly.core.model.PageQuery;

/**
 * @author 谷子毅
 * @date 2022/12/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class NoticePageReqDTO extends PageQuery {
    /** 消息类型 */
    private NoticeTypeEnum noticeType;

    /** 关联用户编号 */
    private String noticeUserId;

    /** 状态 */
    private NoticeStatusEnum noticeStatus;
}
