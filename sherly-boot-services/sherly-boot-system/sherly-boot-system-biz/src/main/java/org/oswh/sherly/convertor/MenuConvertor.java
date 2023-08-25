package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.generic.dto.BasicMenuInfoRespDTO;
import org.oswh.sherly.model.MenuDO;

@Mapper
public interface MenuConvertor {
    MenuConvertor INSTANCE = Mappers.getMapper(MenuConvertor.class);

    BasicMenuInfoRespDTO convertToInfoRespDTO(MenuDO menu);
}
