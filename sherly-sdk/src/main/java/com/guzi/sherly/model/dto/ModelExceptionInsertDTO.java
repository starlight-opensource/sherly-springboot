package com.guzi.sherly.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ModelExceptionInsertDTO {

    @ApiModelProperty(value = "模块信息")
    private ModelInsertDTO modelInsertDTO;

    @ApiModelProperty(value = "异常信息")
    private ExceptionInsertDTO exceptionInsertDTO;
}
