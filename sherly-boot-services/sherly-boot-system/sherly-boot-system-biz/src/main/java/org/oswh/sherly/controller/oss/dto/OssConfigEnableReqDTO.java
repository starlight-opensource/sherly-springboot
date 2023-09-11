package org.oswh.sherly.controller.oss.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 对象存储激活的dto
 */
@Data
public class OssConfigEnableReqDTO {
    /** 配置id */
    @Schema(description = "配置id")
    @NotNull
    private String configId;
}
