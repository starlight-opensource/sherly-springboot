package cn.starlightsoftware.sherly.controller.admin.file.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2024/5/27
 */
@Data
public class FileUploadRespVO {

    @Schema(description = "访问url")
    private String accessUrl;
}
