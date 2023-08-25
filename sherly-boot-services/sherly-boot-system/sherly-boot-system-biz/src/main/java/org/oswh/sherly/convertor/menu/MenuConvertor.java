package org.oswh.sherly.convertor.menu;

import org.apache.ibatis.annotations.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.generic.dto.BasicMenuInfoRespDTO;
import org.oswh.sherly.controller.menu.dto.MenuInsertReqDTO;
import org.oswh.sherly.controller.menu.dto.MenuRespDTO;
import org.oswh.sherly.controller.menu.dto.MenuUpdateReqDTO;
import org.oswh.sherly.model.MenuDO;

@Mapper
public interface MenuConvertor {

    MenuConvertor INSTANCE = Mappers.getMapper(MenuConvertor.class);

    MenuRespDTO menuDOToMenuRespDTO(MenuDO menuDO);
    MenuDO menuInsertReqDTOToMenuDO(MenuInsertReqDTO dto);

    void updateMenuDOFromMenuUpdateReqDTO(MenuUpdateReqDTO dto, @MappingTarget MenuDO menuDO);

    BasicMenuInfoRespDTO convertToInfoRespDTO(MenuDO menuDO);
}
