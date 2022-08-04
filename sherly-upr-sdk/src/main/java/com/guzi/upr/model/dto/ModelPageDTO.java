package com.guzi.upr.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ModelPageDTO {

    @ApiModelProperty(value = "模块名称")
    private String modelName;

    @ApiModelProperty("当前页")
    private Integer current=0;

    @ApiModelProperty("当前页的大小")
    private Integer size=1;

}
