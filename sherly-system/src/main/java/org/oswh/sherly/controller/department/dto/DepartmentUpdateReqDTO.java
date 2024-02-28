package org.oswh.sherly.controller.department.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author 谷子毅
 * @date 2022/4/6
 */
@Data
public class DepartmentUpdateReqDTO {
    /** 部门编号 */
    @Schema(description = "部门编号")
    @NotNull
    private String departmentId;

    /** 部门名称 */
    @Schema(description = "部门名称")
    @NotBlank
    private String departmentName;

    /** 描述 */
    @Schema(description = "描述")
    private String description;

    /** 父部门编号 */
    @Schema(description = "父部门编号")
    @NotNull
    private String parentId;

    /** 排序 */
    @Schema(description = "排序")
    @NotNull
    private Integer sort;
}
