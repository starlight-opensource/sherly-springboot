package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.department.dto.DepartmentInsertReqDTO;
import org.oswh.sherly.controller.department.dto.DepartmentRespDTO;
import org.oswh.sherly.controller.department.dto.DepartmentUpdateReqDTO;
import org.oswh.sherly.model.DepartmentDO;

import java.util.List;

@Mapper
public interface DepartmentConvertor {
    DepartmentConvertor INSTANCE = Mappers.getMapper(DepartmentConvertor.class);

    List<DepartmentRespDTO> convertToRespDTO(List<DepartmentDO> departments);

    DepartmentDO convertToDO(DepartmentInsertReqDTO department);

    DepartmentDO convertToDO(DepartmentUpdateReqDTO department);

}
