package org.oswh.sherly.controller.department.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class DepartmentDeleteReqDTO {

    /** 部门id */
    @NotNull
    @Schema(description = "部门id")
    private String departmentId;

}
