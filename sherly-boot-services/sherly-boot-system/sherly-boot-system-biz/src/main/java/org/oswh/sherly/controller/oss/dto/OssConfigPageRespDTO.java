package org.oswh.sherly.controller.oss.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author 谷子毅
 * @date 2022/6/24
 */
@Data
public class OssConfigPageRespDTO {
    /** 配置编号 */
    @Schema(description = "配置编号")
    private String configId;

    /** 配置名称 */
    @Schema(description = "配置名称")
    private String configName;

    /** 存储方式[enum] */
    @Schema(description = "存储方式[enum]")
    private Integer type;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 可用性[enum] */
    @Schema(description = "可用性[enum]")
    private Integer usable;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;
}
