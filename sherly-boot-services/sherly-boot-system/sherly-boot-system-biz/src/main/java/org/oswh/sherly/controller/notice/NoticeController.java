package org.oswh.sherly.controller.notice;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.notice.dto.NoticeClearListReqDTO;
import org.oswh.sherly.controller.notice.dto.NoticePageReqDTO;
import org.oswh.sherly.controller.notice.dto.NoticePageRespDTO;
import org.oswh.sherly.controller.notice.dto.NoticeResetListReqDTO;
import org.oswh.sherly.manager.notice.NoticeManager;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author 谷子毅
 * @date 2022/12/29
 */
@RestController
@Tag(name = "消息相关")
@RequestMapping("/api/module")
@Validated
public class NoticeController {

    @Resource
    private NoticeManager noticeManager;

    @GetMapping("/list_page")
    @Operation(summary = "消息分页")
    public Result<PageResult<NoticePageRespDTO>> listPage(@ParameterObject NoticePageReqDTO dto) {
        return Result.success(noticeManager.listPage(dto));
    }

    @PutMapping("/clear_list")
    @Operation(summary = "消息部分设置已读")
    public Result<?> clearList(@RequestBody NoticeClearListReqDTO dto) {
        noticeManager.clearList(dto);
        return Result.success();
    }

    @PutMapping("/clear_all")
    @Operation(summary = "消息全部设置已读")
    public Result<?> clearAll() {
        noticeManager.clearAll();
        return Result.success();
    }

    @PutMapping("/reset_list")
    @Operation(summary = "消息部分设置未读")
    public Result<?> resetList(@RequestBody NoticeResetListReqDTO dto) {
        noticeManager.resetList(dto);
        return Result.success();
    }

}
