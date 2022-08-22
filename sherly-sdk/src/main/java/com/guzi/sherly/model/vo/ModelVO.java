package com.guzi.sherly.model.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class ModelVO {

    /** 模块id */
    @ApiModelProperty(value = "模块id")
    private Integer modelId;

    /** 模块名称 */
    @ApiModelProperty(value = "模块名称")
    private String modelName;

    /** 模块描述 */
    @ApiModelProperty(value = "模块描述")
    private String modelDesception;
}
