package org.oswh.sherly.controller.department.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author 周孟凡
 * @date 2022/3/30
 */
@Data
public class DepartmentInsertReqDTO {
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
