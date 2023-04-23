package org.oswh.sherly.controller.notice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2023/1/4
 */
@Data
public class NoticeClearListReqDTO {
    /** 消息编号列表 */
    @Schema(description = "消息编号列表")
    private List<String> noticeIds;
}
