package com.guzi.sherly.model.dto;

import com.guzi.sherly.model.PageQuery;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ModelExceptionPageDTO extends PageQuery {

    /** 模块名称 */
    @ApiModelProperty(value = "模块名称")
    private String modelName;

    /** 异常编号 */
    @ApiModelProperty(value = "异常编号")
    private  String exceptionCode;
}
