package cn.starlightsoftware.sherly.controller.admin.file.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 */
@Data
public class FileRecordRespVO {

    @Schema(description = "文件编号")
    private String fileId;

}
