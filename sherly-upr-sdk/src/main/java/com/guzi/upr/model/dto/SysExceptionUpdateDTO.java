package com.guzi.upr.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * @author linlong
 * @date 2022/8/4
 */
@Data
public class SysExceptionUpdateDTO {
    /** id */
    @ApiModelProperty(value = "id", required = true)
    @NotNull
    private Long id;

    /** 模块名称 */
    @ApiModelProperty(value = "模块名称", required = true)
    @NotEmpty
    private String moduleName;

    /** 异常编号 */
    @ApiModelProperty(value = "异常编号", required = true)
    @NotEmpty
    private String exceptionCode;

    /** 异常描述 */
    @ApiModelProperty(value = "异常描述")
    private String exceptionDescription;

    /** 异常提示 */
    @ApiModelProperty(value = "异常提示", required = true)
    @NotEmpty
    private String exceptionPrompt;


}
