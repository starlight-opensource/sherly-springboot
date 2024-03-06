package org.oswh.sherly.manager;

import org.oswh.sherly.controller.dto.NoticeClearListReqDTO;
import org.oswh.sherly.controller.dto.NoticePageReqDTO;
import org.oswh.sherly.controller.dto.NoticePageRespDTO;
import org.oswh.sherly.controller.dto.NoticeResetListReqDTO;
import org.oswh.sherly.controller.enums.NoticeTypeEnum;
import org.oswh.sherly.core.model.PageResult;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/12/29
 */
public interface NoticeManager {

    void saveList(NoticeTypeEnum noticeType, String noticeTitle, String noticeText, List<String> userIds);

    PageResult<NoticePageRespDTO> listPage(NoticePageReqDTO dto);

    void clearList(NoticeClearListReqDTO dto);

    void clearAll();

    void resetList(NoticeResetListReqDTO dto);
}
