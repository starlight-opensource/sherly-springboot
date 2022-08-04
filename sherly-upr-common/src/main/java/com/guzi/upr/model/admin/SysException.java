package com.guzi.upr.model.admin;

import com.baomidou.mybatisplus.annotation.*;
import com.guzi.upr.model.BaseModel;
import lombok.Data;

import java.util.Date;

/**
 * @author linlong
 * @CreateDate 2022/8/4 9:23
 * @ProjectDetails test
 */

@Data
@TableName("sys_exception")
public class Exception extends BaseModel {
    /** id */
    @TableId(type=IdType.AUTO)
    private Integer id;

    /** 模块名称 */
    private String moduleName;

    /** 模块描述 */
    private String moduleDescription;

    /** 异常提示 */
    private String exceptionDescription;

    /** 异常描述 */
    private String exceptionPrompt;


}
