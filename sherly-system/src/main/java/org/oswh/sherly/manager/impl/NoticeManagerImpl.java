package org.oswh.sherly.manager.impl;

import org.oswh.sherly.controller.dto.NoticeClearListReqDTO;
import org.oswh.sherly.controller.dto.NoticePageReqDTO;
import org.oswh.sherly.controller.dto.NoticePageRespDTO;
import org.oswh.sherly.controller.dto.NoticeResetListReqDTO;
import org.oswh.sherly.controller.enums.NoticeTypeEnum;
import org.oswh.sherly.core.model.PageResult;
import org.oswh.sherly.core.modules.security.util.SecurityUtil;
import org.oswh.sherly.manager.NoticeManager;
import org.oswh.sherly.mapper.NoticeMapper;
import org.oswh.sherly.model.NoticeDO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author 谷子毅
 * @date 2024/3/6
 */
@Service
public class NoticeManagerImpl implements NoticeManager {

    @Resource
    private NoticeMapper noticeMapper;

    /**
     * 消息新增
     * @param noticeType
     * @param noticeTitle
     * @param noticeText
     * @param userIds
     */
    @Override
    public void saveList(NoticeTypeEnum noticeType, String noticeTitle, String noticeText, List<String> userIds) {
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
    @Override
    public PageResult<NoticePageRespDTO> listPage(NoticePageReqDTO dto) {
        return noticeMapper.selectPage(dto);
    }

    /**
     * 消息部分设置已读
     * @param dto
     */
    @Override
    public void clearList(NoticeClearListReqDTO dto) {
        List<String> noticeIds = dto.getNoticeIds();
        noticeMapper.clearList(noticeIds);
    }

    /**
     * 消息全部设置已读
     */
    @Override
    public void clearAll() {
        noticeMapper.clearAll(SecurityUtil.getUserId());
    }

    /**
     * 消息部分设置未读
     * @param dto
     */
    @Override
    public void resetList(NoticeResetListReqDTO dto) {
        List<String> noticeIds = dto.getNoticeIds();
        noticeMapper.resetList(noticeIds);
    }

}
