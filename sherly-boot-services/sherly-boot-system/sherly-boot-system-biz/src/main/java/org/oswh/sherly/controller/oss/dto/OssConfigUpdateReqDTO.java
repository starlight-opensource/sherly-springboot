package org.oswh.sherly.controller.oss.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Map;

/**
 * @author 谷子毅
 * @date 2022/6/26
 */
@Data
public class OssConfigUpdateReqDTO {

    /** 配置编号 */
    @Schema(description = "配置编号")
    @NotNull
    private String configId;

    /** 配置名称 */
    @Schema(description = "配置名称")
    @NotBlank
    private String configName;

    /** 存储方式[enum] */
    @Schema(description = "存储方式[enum]")
    @NotNull
    private Integer type;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 具体配置 */
    @Schema(description = "具体配置")
    @NotNull
    private Map<String, Object> config;
}
