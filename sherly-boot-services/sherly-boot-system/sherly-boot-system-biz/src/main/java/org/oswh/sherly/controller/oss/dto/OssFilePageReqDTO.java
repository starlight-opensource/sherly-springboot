package org.oswh.sherly.controller.oss.dto;

import cn.hutool.core.date.DatePattern;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.PageQuery;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/6/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OssFilePageReqDTO extends PageQuery {
    /** 文件名称 */
    @Schema(description = "文件名称")
    private String fileName;

    /** 文件相对路径 */
    @Schema(description = "文件相对路径")
    private String path;

    /** 开始时间 */
    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date beginTime;

    /** 结束时间 */
    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date endTime;
}
