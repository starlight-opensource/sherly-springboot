package org.oswh.sherly.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.BaseModel;

/**
 * @author 谷子毅
 * @date 2022/3/28
 */
@Data
@TableName("sys_department")
@EqualsAndHashCode(callSuper = true)
public class DepartmentDO extends BaseModel {
    /** 部门编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String departmentId;

    /** 部门名称 */
    private String departmentName;

    /** 描述 */
    private String description;

    /** 父部门编号 */
    private String parentId;

    /** 排序 */
    private Integer sort;
}
