package com.guzi.upr.model.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author linlong
 * @date 2022/8/4
 */
@Data
public class SysExceptionSelectAllVO {
    /** 模块列表 */
    @ApiModelProperty(value = "模块列表")
    private List<SysExceptionModuleSelectVO> moduleVO;

    /** 异常列表 */
    @ApiModelProperty(value = "异常列表")
    private List<SysExceptionSelectVO>  exceptionVO;

}
