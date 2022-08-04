package com.guzi.upr.model.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author linlong
 * @date 2022/8/4
 */
@Data
public class SysExceptionModuleSelectVO {
    /** id */
    @ApiModelProperty(value = "id")
    private Long id;

    /** 模块名称 */
    @ApiModelProperty(value = "模块名称")
    private String moduleName;

}
