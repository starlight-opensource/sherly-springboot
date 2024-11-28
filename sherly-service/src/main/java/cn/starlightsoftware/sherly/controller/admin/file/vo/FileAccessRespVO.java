package cn.starlightsoftware.sherly.controller.admin.file.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 谷子毅
 */
@Data
public class FileAccessRespVO {

    @Schema(description = "文件访问URL")
    private List<String> accessUrls;
}
