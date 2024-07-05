package org.oswh.sherly.controller.admin.file;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.controller.admin.file.vo.FileUploadReqVO;
import org.oswh.sherly.controller.admin.file.vo.FileUploadRespVO;
import org.oswh.sherly.model.Result;
import org.oswh.sherly.service.file.FileService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static org.oswh.sherly.model.Result.success;

/**
 * @author 谷子毅
 * @date 2024/5/27
 */
@Validated
@Tag(name = "文件")
@RestController
@RequestMapping("/infra/file")
public class FileController {

    @Resource
    private FileService fileService;

    @PostMapping("/upload")
    @Operation(summary = "文件上传")
    public Result<FileUploadRespVO> upload(@RequestParam FileUploadReqVO reqVO) {
        return success(fileService.upload(reqVO.getFile(), reqVO.getPath()));
    }

}
