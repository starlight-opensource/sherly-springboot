package cn.starlightsoftware.sherly.controller.admin.file.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 谷子毅
 * @date 2024/6/12
 */
@Data
public class FilePreSignedRespVO {

    @Schema(description = "预签名url")
    private String preSignedUrl;

    @Schema(description = "访问url")
    private String accessUrl;
}
