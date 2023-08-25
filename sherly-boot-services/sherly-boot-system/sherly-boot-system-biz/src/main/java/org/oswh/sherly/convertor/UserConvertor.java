package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.generic.dto.BasicUserInfoRespDTO;
import org.oswh.sherly.model.UserDO;

@Mapper
public interface UserConvertor {
    UserConvertor INSTANCE = Mappers.getMapper(UserConvertor.class);

    BasicUserInfoRespDTO convertToInfoRespDTO(UserDO user);
}
