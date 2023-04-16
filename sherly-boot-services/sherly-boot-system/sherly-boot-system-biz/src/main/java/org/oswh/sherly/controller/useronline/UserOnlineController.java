package org.oswh.sherly.controller.useronline;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.useronline.dto.UserOnlineSelectReqDTO;
import org.oswh.sherly.controller.useronline.dto.UserOnlineSelectRespDTO;
import org.oswh.sherly.service.user.UserOnlineService;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/5/18
 */
@RestController
@RequestMapping("/api/user_online")
@Tag(name = "在线用户相关")
@Validated
public class UserOnlineController {

    @Resource
    private UserOnlineService userOnlineService;

    @GetMapping("/list_all")
    @PreAuthorize("hasAnyAuthority('user_online:list_all')")
    @Operation(summary = "在线用户列表")
    public Result<List<UserOnlineSelectRespDTO>> listAll(@ParameterObject UserOnlineSelectReqDTO dto) {
        return Result.success(userOnlineService.listAll(dto));
    }

    @DeleteMapping("/force_quit")
    @PreAuthorize("hasAnyAuthority('user_online:force_quit')")
    @Operation(summary = "强制退出")
    public Result<?> forceQuit(@RequestParam String sessionId) {
        userOnlineService.forceQuit(sessionId);
        return Result.success();
    }
}
