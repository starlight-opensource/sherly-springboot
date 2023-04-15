package com.guzi.sherly.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guzi.sherly.common.model.PageResult;
import com.guzi.sherly.modules.notice.dao.NoticeDao;
import com.guzi.sherly.modules.notice.dto.NoticeClearListReqDTO;
import com.guzi.sherly.modules.notice.dto.NoticePageReqDTO;
import com.guzi.sherly.modules.notice.dto.NoticePageRespDTO;
import com.guzi.sherly.modules.notice.dto.NoticeResetListReqDTO;
import com.guzi.sherly.modules.notice.enums.NoticeTypeEnum;
import com.guzi.sherly.modules.notice.model.NoticeDO;
import org.springframework.beans.BeanUtils;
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
    private NoticeDao noticeDao;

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

        noticeDao.saveBatch(list);
    }

    /**
     * 消息分页
     * @param dto
     * @return
     */
    public PageResult<NoticePageRespDTO> listPage(NoticePageReqDTO dto) {
        Page<NoticeDO> page = noticeDao.listPage(dto);
        List<NoticePageRespDTO> result = page.getRecords().stream().map(e -> {
            NoticePageRespDTO vo = new NoticePageRespDTO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).collect(Collectors.toList());

        return PageResult.build(result, page.getTotal());
    }

    /**
     * 消息部分设置已读
     * @param dto
     */
    public void clearList(NoticeClearListReqDTO dto) {
        List<Long> noticeIds = dto.getNoticeIds();
        noticeDao.clearList(noticeIds);
    }

    /**
     * 消息全部设置已读
     */
    public void clearAll() {
        noticeDao.clearAll();
    }

    /**
     * 消息部分设置未读
     * @param dto
     */
    public void resetList(NoticeResetListReqDTO dto) {
        List<Long> noticeIds = dto.getNoticeIds();
        noticeDao.resetList(noticeIds);
    }
}
