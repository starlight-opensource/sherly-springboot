package com.guzi.upr.model.admin;

import com.baomidou.mybatisplus.annotation.*;
import com.guzi.upr.model.BaseModel;
import lombok.Data;

/**
 * @author linlong
 * @date 2022/8/4
 */

@Data
@TableName("sys_exception")
public class SysException extends BaseModel {
    /** id */
    @TableId(type=IdType.AUTO)
    private Long id;

    /** 模块名称 */
    private String moduleName;

    /** 模块描述 */
    private String moduleDescription;

    /** 异常编号 */
    private String exceptionCode;

    /** 异常提示 */
    private String exceptionDescription;

    /** 异常描述 */
    private String exceptionPrompt;


}
