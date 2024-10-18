package cn.starlightsoftware.sherly.controller.admin.file.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2024/6/12
 */
@Data
public class FilePreSignedReqVO {

    @Schema(description = "路径", example = "/file/2020-10-01/a.pdf")
    private String path;
}
