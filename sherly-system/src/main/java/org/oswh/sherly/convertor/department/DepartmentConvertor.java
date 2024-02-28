package org.oswh.sherly.convertor.department;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.department.dto.DepartmentInsertReqDTO;
import org.oswh.sherly.controller.department.dto.DepartmentRespDTO;
import org.oswh.sherly.controller.department.dto.DepartmentUpdateReqDTO;
import org.oswh.sherly.model.DepartmentDO;

@Mapper
public interface DepartmentConvertor {

    DepartmentConvertor DepartmentConvertor = Mappers.getMapper(DepartmentConvertor.class);

    DepartmentRespDTO convertToRespDTO(DepartmentDO departmentDO);

    DepartmentDO convertToDO(DepartmentInsertReqDTO reqDTO);

    DepartmentDO convertToDO(DepartmentUpdateReqDTO reqDTO);

}
