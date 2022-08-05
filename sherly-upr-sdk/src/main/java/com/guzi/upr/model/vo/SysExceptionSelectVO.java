package com.guzi.upr.model.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author linlong
 * @date 2022/8/4
 */
@Data
public class SysExceptionSelectVO {

    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;

    /**
     * 模块名称
     */
    @ApiModelProperty(value = "所属模块")
    private String moduleName;

    /** 异常编号 */
    @ApiModelProperty(value = "异常编号")
    private String exceptionCode;

    /** 异常描述 */
    @ApiModelProperty(value = "异常描述")
    private String exceptionDescription;

    /** 异常提示 */
    @ApiModelProperty(value = "异常提示")
    private String exceptionPrompt;

}
