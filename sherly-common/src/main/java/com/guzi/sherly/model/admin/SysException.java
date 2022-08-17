package com.guzi.sherly.model.admin;

import com.baomidou.mybatisplus.annotation.*;
import com.guzi.sherly.model.BaseModel;
import lombok.Data;

@Data
@TableName("sys_exception")
public class SysException extends BaseModel {

    /** 异常主键id */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 模块名称 */
    private String name;

    /** 模块类型 */
    private Integer type;

    /** 模块描述 */
    private String desception;

    /** 异常编号 */
    private String code;

    private Integer parentId;

//    /** 创建时间 */
//    @TableField(fill = FieldFill.INSERT)
//    private Data createTime;
//
//    /** 创建人Id */
//    private Long createUserId;
//
//    /** 更新时间 */
//    @TableField(fill = FieldFill.INSERT_UPDATE)
//    private Data updateTime;
//
//    /** 更新人Id */
//    private Long updateUserId;
//
//    /** 逻辑删除 */
//    @TableField(select = false)
//    private Integer isDeleted;
}
