package com.guzi.upr.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ExceptionPageDTO {

    @ApiModelProperty(value = "异常编号")
    private String exceptionCode;

    @ApiModelProperty("当前页")
    private Integer current=0;

    @ApiModelProperty("当前页的大小")
    private Integer size=1;
}
