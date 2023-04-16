package org.oswh.sherly.controller.email;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.email.dto.EmailConfigReqDTO;
import org.oswh.sherly.controller.email.dto.EmailConfigRespDTO;
import org.oswh.sherly.controller.email.dto.EmailSendReqDTO;
import org.oswh.sherly.manager.email.EmailManager;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * @author 谷子毅
 * @date 2022/6/8
 */
@RestController
@RequestMapping("/api/email")
@Tag(name = "邮件相关")
@Validated
public class EmailController {

    @Resource
    private EmailManager emailManager;

    @GetMapping("/get_one")
    @PreAuthorize("hasAnyAuthority('email:get_one')")
    @Operation(summary = "邮件配置详情")
    public Result<EmailConfigRespDTO> getOne() {
        return Result.success(emailManager.getOne());
    }

    @PostMapping("/save_or_update")
    @PreAuthorize("hasAnyAuthority('email:save_or_update')")
    @Operation(summary = "邮件配置保存或修改")
    public Result<?> saveOrUpdateOne(@RequestBody @Valid EmailConfigReqDTO dto) {
        emailManager.saveOrUpdate(dto);
        return Result.success();
    }

    @PostMapping("/send")
    @PreAuthorize("hasAnyAuthority('email:send')")
    @Operation(summary = "邮件发送")
    public Result<?> send(@RequestBody @Valid EmailSendReqDTO dto) {
        emailManager.send(dto);
        return Result.success();
    }

}
