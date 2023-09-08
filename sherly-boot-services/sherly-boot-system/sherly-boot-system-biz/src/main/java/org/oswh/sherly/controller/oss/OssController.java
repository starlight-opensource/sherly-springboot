package org.oswh.sherly.controller.oss;

import cn.hutool.core.io.IoUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.model.Result;
import org.oswh.sherly.controller.oss.dto.OssFilePageReqDTO;
import org.oswh.sherly.controller.oss.dto.OssFilePageRespDTO;
import org.oswh.sherly.manager.oss.OssManager;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;

/**
 * @author 谷子毅
 * @date 2022/6/26
 */
@RestController
@RequestMapping("/api/oss")
@Tag(name = "对象存储相关")
@Validated
public class OssController {

    @Resource
    private OssManager ossManager;

    @GetMapping("/list_page")
    @PreAuthorize("hasAnyAuthority('oss:list_page')")
    @Operation(summary = "文件分页")
    public Result<PageResult<OssFilePageRespDTO>> listPage(@ParameterObject OssFilePageReqDTO dto) {
        return Result.success(ossManager.listPage(dto));
    }

    @PostMapping("/upload_one")
    @PreAuthorize("hasAnyAuthority('oss:upload_one')")
    @Operation(summary = "文件上传")
    public Result<String> uploadOne(@RequestParam MultipartFile file) {
        return Result.success(ossManager.uploadOne(file, null));
    }

    @GetMapping("/direct_upload_one")
    @Operation(summary = "文件直传")
    public Result<String> directUploadOne(@RequestParam String fileName) {
        return Result.success(ossManager.directUploadOne(fileName));
    }

    @GetMapping("/download_one")
    @PreAuthorize("hasAnyAuthority('oss:download_one')")
    @Operation(summary = "文件下载")
    public void downloadOne(HttpServletResponse response, @RequestParam String path) throws IOException {
        byte[] fileBytes = ossManager.downloadOne(path);
        response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(path, "UTF-8"));
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
        IoUtil.write(response.getOutputStream(), false, fileBytes);
    }

    @GetMapping("/access_url")
    @PreAuthorize("hasAnyAuthority('oss:access_url')")
    @Operation(summary = "文件链接")
    public Result<String> accessUrl(@RequestParam String path) {
        return Result.success(ossManager.accessUrl(path));
    }

    @DeleteMapping("/remove_one")
    @PreAuthorize("hasAnyAuthority('oss:remove_one')")
    @Operation(summary = "文件删除")
    public Result removeOne(@RequestParam String fileId) {
        ossManager.removeOne(fileId);
        return Result.success();
    }
}
