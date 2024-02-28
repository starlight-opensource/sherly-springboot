package org.oswh.sherly.controller.oss.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/6/29
 */
@Data
public class OssFilePageRespDTO {
    /** 文件编号 */
    @Schema(description = "文件编号")
    private String fileId;

    /** 文件名称 */
    @Schema(description = "文件名称")
    private String fileName;

    /** 文件相对路径 */
    @Schema(description = "文件相对路径")
    private String path;

    /** 文件类型 */
    @Schema(description = "文件类型")
    private String fileType;

    /** 文件大小 */
    @Schema(description = "文件大小")
    private Integer size;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;
}
