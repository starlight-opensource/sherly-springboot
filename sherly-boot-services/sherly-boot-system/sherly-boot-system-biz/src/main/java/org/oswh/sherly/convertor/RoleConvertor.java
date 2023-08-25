package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.generic.dto.BasicRoleInfoRespDTO;
import org.oswh.sherly.model.RoleDO;

@Mapper
public interface RoleConvertor {
    RoleConvertor INSTANCE = Mappers.getMapper(RoleConvertor.class);

    BasicRoleInfoRespDTO convertToInfoRespDTO(RoleDO role);
}
