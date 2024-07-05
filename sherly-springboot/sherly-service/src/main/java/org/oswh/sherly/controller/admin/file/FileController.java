package org.oswh.sherly.controller.admin.file;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.oswh.sherly.controller.admin.file.vo.FilePreSignedReqVO;
import org.oswh.sherly.controller.admin.file.vo.FilePreSignedRespVO;
import org.oswh.sherly.controller.admin.file.vo.FileUploadReqVO;
import org.oswh.sherly.controller.admin.file.vo.FileUploadRespVO;
import org.oswh.sherly.model.Result;
import org.oswh.sherly.service.file.FileService;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
    public Result<FileUploadRespVO> upload(FileUploadReqVO reqVO) {
        return success(fileService.upload(reqVO.getFile(), reqVO.getPath()));
    }

    @GetMapping("/preSigned")
    @Operation(summary = "文件上传预签名")
    public Result<FilePreSignedRespVO> preSigned(@ParameterObject FilePreSignedReqVO reqVO) {
        return success(fileService.preSigned(reqVO));
    }

}
