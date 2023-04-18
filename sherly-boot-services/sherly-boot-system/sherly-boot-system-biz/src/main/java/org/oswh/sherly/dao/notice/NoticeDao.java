package org.oswh.sherly.dao.notice;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.common.security.util.SecurityUtil;
import org.oswh.sherly.controller.notice.dto.NoticePageReqDTO;
import org.oswh.sherly.mapper.notice.NoticeMapper;
import org.oswh.sherly.model.NoticeDO;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.oswh.sherly.controller.notice.enums.NoticeStatusEnum.READ;
import static org.oswh.sherly.controller.notice.enums.NoticeStatusEnum.UNREAD;


/**
 * @author 谷子毅
 * @date 2022/12/29
 */
@Service
public class NoticeDao extends SherlyServiceImpl<NoticeMapper, NoticeDO> {

    /**
     * 消息分页
     * @param dto
     * @return
     */
    public Page<NoticeDO> listPage(NoticePageReqDTO dto) {
        SherlyLambdaQueryWrapper<NoticeDO> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper.eqIfExist(NoticeDO::getNoticeType, dto.getNoticeType())
                .eqIfExist(NoticeDO::getNoticeUserId, dto.getNoticeUserId())
                .eqIfExist(NoticeDO::getNoticeStatus, dto.getNoticeStatus());
        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
    }

    /**
     * 根据消息编号设置消息状态为未读
     * @param noticeIds
     */
    public void clearList(List<Long> noticeIds) {
        LambdaUpdateWrapper<NoticeDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.in(NoticeDO::getNoticeId, noticeIds)
                .set(NoticeDO::getNoticeStatus, READ);
        this.update(wrapper);
    }

    /**
     * 根据关联用户编号设置消息状态为已读
     */
    public void clearAll() {
        LambdaUpdateWrapper<NoticeDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(NoticeDO::getNoticeUserId, SecurityUtil.getUserId())
                .set(NoticeDO::getNoticeStatus, READ);
        this.update(wrapper);
    }

    /**
     * 根据消息编号设置消息状态为未读
     * @param noticeIds
     */
    public void resetList(List<Long> noticeIds) {
        LambdaUpdateWrapper<NoticeDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.in(NoticeDO::getNoticeId, noticeIds)
                .set(NoticeDO::getNoticeStatus, UNREAD);
        this.update(wrapper);
    }
}
