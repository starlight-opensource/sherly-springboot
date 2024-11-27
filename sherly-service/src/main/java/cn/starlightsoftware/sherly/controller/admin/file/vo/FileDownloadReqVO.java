package cn.starlightsoftware.sherly.controller.admin.file.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author 谷子毅
 */
@Data
public class FileDownloadReqVO {

    @Schema(description = "文件编号", example = "1")
    @NotNull
    private String fileId;

}
