package com.guzi.upr.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @author linlong
 * @CreateDate 2022/8/4 10:13
 * @ProjectDetails test
 */
@Data
public class ExceptionUpdateDTO {
    /** id */
    @ApiModelProperty(value = "异常id", required = true)
    @NotEmpty
    private Integer id;

    /** 模块名称 */
    @ApiModelProperty(value = "模块名称", required = true)
    @NotEmpty
    private String moduleName;

    /** 模块描述 */
    @ApiModelProperty(value = "模块描述", required = true)
    @NotEmpty
    private String moduleDescription;

    /** 异常描述 */
    @ApiModelProperty(value = "异常描述", required = true)
    @NotEmpty
    private String exceptionDescription;

    /** 异常提示 */
    @ApiModelProperty(value = "异常提示", required = true)
    @NotEmpty
    private String exceptionPrompt;


}
