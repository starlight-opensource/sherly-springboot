package com.guzi.sherly.model.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ExceptionVO {

    /** 异常id */
    @ApiModelProperty(value = "异常id")
    private Integer exceptionId;

    /** 模块名称 */
    @ApiModelProperty(value = "模块名称")
    private String ModelName;

    /** 异常提示 */
    @ApiModelProperty(value = "异常提示")
    private String exceptionTip;

    /** 异常描述 */
    @ApiModelProperty(value = "异常描述")
    private String exceptionDesception;

    /** 异常编号 */
    @ApiModelProperty(value = "异常编号")
    private String exceptionCode;

}
