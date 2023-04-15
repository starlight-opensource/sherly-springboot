package com.guzi.sherly.controller;

import com.guzi.sherly.common.model.PageResult;
import com.guzi.sherly.common.model.Result;
import com.guzi.sherly.manager.NoticeManager;
import com.guzi.sherly.modules.notice.dto.NoticeClearListReqDTO;
import com.guzi.sherly.modules.notice.dto.NoticePageReqDTO;
import com.guzi.sherly.modules.notice.dto.NoticePageRespDTO;
import com.guzi.sherly.modules.notice.dto.NoticeResetListReqDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public Result<PageResult<NoticePageRespDTO>> listPage(NoticePageReqDTO dto) {
        return Result.success(noticeManager.listPage(dto));
    }

    @PutMapping("/clear_list")
    @Operation(summary = "消息部分设置已读")
    public Result clearList(NoticeClearListReqDTO dto) {
        noticeManager.clearList(dto);
        return Result.success();
    }

    @PutMapping("/clear_all")
    @Operation(summary = "消息全部设置已读")
    public Result clearAll() {
        noticeManager.clearAll();
        return Result.success();
    }

    @PutMapping("/reset_list")
    @Operation(summary = "消息部分设置未读")
    public Result resetList(NoticeResetListReqDTO dto) {
        noticeManager.resetList(dto);
        return Result.success();
    }

}
