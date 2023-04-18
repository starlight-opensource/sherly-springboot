package org.oswh.sherly.manager.notice;

import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.common.security.util.SecurityUtil;
import org.oswh.sherly.controller.notice.dto.NoticeClearListReqDTO;
import org.oswh.sherly.controller.notice.dto.NoticePageReqDTO;
import org.oswh.sherly.controller.notice.dto.NoticePageRespDTO;
import org.oswh.sherly.controller.notice.dto.NoticeResetListReqDTO;
import org.oswh.sherly.controller.notice.enums.NoticeTypeEnum;
import org.oswh.sherly.mapper.notice.NoticeMapper;
import org.oswh.sherly.model.NoticeDO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author 谷子毅
 * @date 2022/12/29
 */
@Service
public class NoticeManager {

    @Resource
    private NoticeMapper noticeMapper;

    /**
     * 消息新增
     * @param noticeType
     * @param noticeTitle
     * @param noticeText
     * @param userIds
     */
    public void saveList(NoticeTypeEnum noticeType, String noticeTitle, String noticeText, List<Long> userIds) {
        List<NoticeDO> list = userIds.stream().map(userId -> {
            NoticeDO noticeDO = new NoticeDO();
            noticeDO.setNoticeType(noticeType);
            noticeDO.setNoticeTitle(noticeTitle);
            noticeDO.setNoticeText(noticeText);
            noticeDO.setNoticeUserId(userId);
            return noticeDO;
        }).collect(Collectors.toList());

        noticeMapper.insertBatch(list);
    }

    /**
     * 消息分页
     * @param dto
     * @return
     */
    public PageResult<NoticePageRespDTO> listPage(NoticePageReqDTO dto) {
        return noticeMapper.selectPage(dto, NoticePageRespDTO.class, new SherlyLambdaQueryWrapper<NoticeDO>()
                .eqIfExist(NoticeDO::getNoticeUserId, dto.getNoticeUserId())
                .eqIfExist(NoticeDO::getNoticeStatus, dto.getNoticeStatus())
                .eqIfExist(NoticeDO::getNoticeType, dto.getNoticeType())
        );
    }

    /**
     * 消息部分设置已读
     * @param dto
     */
    public void clearList(NoticeClearListReqDTO dto) {
        List<Long> noticeIds = dto.getNoticeIds();
        noticeMapper.clearList(noticeIds);
    }

    /**
     * 消息全部设置已读
     */
    public void clearAll() {
        noticeMapper.clearAll(SecurityUtil.getUserId());
    }

    /**
     * 消息部分设置未读
     * @param dto
     */
    public void resetList(NoticeResetListReqDTO dto) {
        List<Long> noticeIds = dto.getNoticeIds();
        noticeMapper.resetList(noticeIds);
    }
}
