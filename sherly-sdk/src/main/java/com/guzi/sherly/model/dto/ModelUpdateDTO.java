package com.guzi.sherly.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ModelUpdateDTO {

    /** 模块id */
    @ApiModelProperty(value = "模块id")
    private Integer modelId;

    /** 模块名称 */
    @ApiModelProperty(value = "模块名称")
    private String modelName;

    /** 模块类型 */
    @ApiModelProperty(value = "模块类型")
    private Integer modelType;

    /** 模块描述 */
    @ApiModelProperty(value = "模块描述")
    private String modelDesception;
}
