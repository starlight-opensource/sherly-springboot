package org.oswh.sherly.mapper.notice;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.oswh.sherly.common.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.model.NoticeDO;
import org.springframework.stereotype.Repository;

import java.util.List;

import static org.oswh.sherly.controller.notice.enums.NoticeStatusEnum.READ;
import static org.oswh.sherly.controller.notice.enums.NoticeStatusEnum.UNREAD;

/**
 * @author 谷子毅
 * @date 2022/12/29
 */
@Repository
public interface NoticeMapper extends SherlyMapper<NoticeDO> {
    /**
     * 根据消息编号设置消息状态为未读
     * @param noticeIds
     */
    default void clearList(List<Long> noticeIds) {
        this.update(new LambdaUpdateWrapper<NoticeDO>()
                .in(NoticeDO::getNoticeId, noticeIds)
                .set(NoticeDO::getNoticeStatus, READ));
    }

    /**
     * 消息全部设置已读
     * @param userId
     */
    default void clearAll(Long userId) {
        this.update(new LambdaUpdateWrapper<NoticeDO>()
                .in(NoticeDO::getNoticeUserId, userId)
                .set(NoticeDO::getNoticeStatus, READ));
    }

    /**
     * 根据消息编号设置消息状态为未读
     * @param noticeIds
     */
    default void resetList(List<Long> noticeIds) {
        this.update(new LambdaUpdateWrapper<NoticeDO>()
                .in(NoticeDO::getNoticeId, noticeIds)
                .set(NoticeDO::getNoticeStatus, UNREAD));
    }
}
