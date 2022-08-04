package com.guzi.upr.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ModelInsertDTO {

    @ApiModelProperty(value = "模块类型")
    private Integer modelType;

    @ApiModelProperty(value = "模块名称")
    private String modelName;

    @ApiModelProperty(value = "模块描述")
    private String modelDesception;
}
