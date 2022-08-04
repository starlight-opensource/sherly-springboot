package com.guzi.upr.model.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ExceptionPageVo {

    @ApiModelProperty(value = "模块名称")
    private String modelName;

    @ApiModelProperty(value = "异常编号")
    private String exceptionCode;

    @ApiModelProperty(value = "异常提示")
    private String execptionTip;

    @ApiModelProperty(value = "异常描述")
    private String exceptionDesception;
}
