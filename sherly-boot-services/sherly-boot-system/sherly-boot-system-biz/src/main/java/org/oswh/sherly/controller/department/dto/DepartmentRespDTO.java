package org.oswh.sherly.controller.department.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/4/6
 */
@Data
public class DepartmentRespDTO {
    /** 部门编号 */
    @Schema(description = "部门编号")
    private String departmentId;

    /** 部门名称 */
    @Schema(description = "部门名称")
    private String departmentName;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 父部门编号 */
    @Schema(description = "父部门编号")
    private String parentId;

    /** 排序 */
    @Schema(description = "排序")
    private Integer sort;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;

    private List<DepartmentRespDTO> children;
}
