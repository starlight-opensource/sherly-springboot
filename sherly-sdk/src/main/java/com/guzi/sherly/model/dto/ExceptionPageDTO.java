package com.guzi.sherly.model.dto;

import com.guzi.sherly.model.PageQuery;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ExceptionPageDTO extends PageQuery {

    /** 异常编号 */
    @ApiModelProperty(value = "异常编号")
    private  String exceptionCode;
}
