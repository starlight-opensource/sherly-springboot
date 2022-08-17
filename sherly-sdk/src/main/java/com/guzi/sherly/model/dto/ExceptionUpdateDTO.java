package com.guzi.sherly.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ExceptionUpdateDTO {

    /** 异常id */
    @ApiModelProperty(value = "异常id")
    private Integer exceptionId;

    /** 异常名称 */
    @ApiModelProperty(value = "异常名称")
    private String exceptionName;

    /** 异常类型 */
    @ApiModelProperty(value = "异常类型")
    private Integer exceptionType;

    /** 异常描述 */
    @ApiModelProperty(value = "异常描述")
    private String exceptionDesception;

    /** 异常编号 */
    @ApiModelProperty(value = "异常编号")
    private String exceptionCode;

    /** 异常父类 */
    @ApiModelProperty(value = "异常父类")
    private Integer parentId;
}
