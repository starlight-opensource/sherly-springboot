package com.guzi.sherly.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ModelExceptionUpdateDTO {

    @ApiModelProperty(value = "模块信息")
    private ModelUpdateDTO modelUpdateDTO;

    @ApiModelProperty(value = "异常信息")
    private ExceptionUpdateDTO exceptionUpdateDTO;
}
