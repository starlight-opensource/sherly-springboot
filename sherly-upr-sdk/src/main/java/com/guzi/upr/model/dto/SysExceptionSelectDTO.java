package com.guzi.upr.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author linlong
 * @date 2022/8/4
 */
@Data
public class SysExceptionModuleSelectDTO {
    /** 模块名称 */
    @ApiModelProperty(value = "模块名称", required = true)
    private String moduleName;

}
