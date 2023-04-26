package org.oswh.sherly.mapper.notice;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.notice.dto.NoticePageReqDTO;
import org.oswh.sherly.controller.notice.dto.NoticePageRespDTO;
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
     * 消息分页
     * @param dto
     * @return
     */
    default PageResult<NoticePageRespDTO> selectPage(NoticePageReqDTO dto) {
        return selectPage(dto, NoticePageRespDTO.class, new SherlyLambdaQueryWrapper<NoticeDO>()
                .eqIfExist(NoticeDO::getNoticeUserId, dto.getNoticeUserId())
                .eqIfExist(NoticeDO::getNoticeStatus, dto.getNoticeStatus())
                .eqIfExist(NoticeDO::getNoticeType, dto.getNoticeType()));
    }

    /**
     * 根据消息编号设置消息状态为未读
     * @param noticeIds
     */
    default void clearList(List<String> noticeIds) {
        this.update(new LambdaUpdateWrapper<NoticeDO>()
                .in(NoticeDO::getNoticeId, noticeIds)
                .set(NoticeDO::getNoticeStatus, READ));
    }

    /**
     * 消息全部设置已读
     * @param userId
     */
    default void clearAll(String userId) {
        this.update(new LambdaUpdateWrapper<NoticeDO>()
                .in(NoticeDO::getNoticeUserId, userId)
                .set(NoticeDO::getNoticeStatus, READ));
    }

    /**
     * 根据消息编号设置消息状态为未读
     * @param noticeIds
     */
    default void resetList(List<String> noticeIds) {
        this.update(new LambdaUpdateWrapper<NoticeDO>()
                .in(NoticeDO::getNoticeId, noticeIds)
                .set(NoticeDO::getNoticeStatus, UNREAD));
    }
}
