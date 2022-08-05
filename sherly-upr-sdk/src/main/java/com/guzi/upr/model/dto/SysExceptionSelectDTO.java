package com.guzi.upr.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author linlong
 * @date 2022/8/4
 */
@Data
public class SysExceptionSelectDTO {
    /** 模块名称 */
    @ApiModelProperty(value = "模块名称")
    private String moduleName;

    /** 异常编号 */
    @ApiModelProperty(value = "异常编号")
    private String exceptionCode;

}
