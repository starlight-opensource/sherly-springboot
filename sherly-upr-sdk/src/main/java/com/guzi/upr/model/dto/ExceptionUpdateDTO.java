package com.guzi.upr.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ExceptionUpdateDTO {

    @ApiModelProperty(value = "主键id")
    private Integer id;

    @ApiModelProperty(value = "模块名称")
    private String modelName;

    @ApiModelProperty(value = "模块类型")
    private Integer modelType;

    @ApiModelProperty(value = "异常编号")
    private String exceptionCode;

    @ApiModelProperty(value = "异常提示")
    private String execptionTip;

    @ApiModelProperty(value = "异常描述")
    private String exceptionDesception;
}
