package cn.starlightsoftware.sherly.controller.admin.file.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2024/6/13
 */
@Data
public class FileRecordReqVO {

    @Schema(description = "原文件名", example = "报价单.docx")
    private String originalName;

    @Schema(description = "存储路径", example = "/path/2024-02-12")
    private String path;

    @Schema(description = "访问地址", example = "https://sherly.starlightsoftware.cn/oss/path/2024-02-12/2ne12ejbu2dn2qakdjiv854.docx")
    private String url;

    @Schema(description = "文件后缀", example = "docx")
    private String suffix;

    @Schema(description = "文件大小", example = "1024")
    private Long size;

}
