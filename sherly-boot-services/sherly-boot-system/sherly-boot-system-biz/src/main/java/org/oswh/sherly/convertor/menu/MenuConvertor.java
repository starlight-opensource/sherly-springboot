package org.oswh.sherly.convertor.menu;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.generic.dto.BasicMenuInfoRespDTO;
import org.oswh.sherly.controller.menu.dto.MenuDetailRespDTO;
import org.oswh.sherly.controller.menu.dto.MenuInsertReqDTO;
import org.oswh.sherly.controller.menu.dto.MenuRespDTO;
import org.oswh.sherly.controller.menu.dto.MenuUpdateReqDTO;
import org.oswh.sherly.model.MenuDO;

@Mapper
public interface MenuConvertor {

    MenuConvertor MenuConvertor = Mappers.getMapper(MenuConvertor.class);

    MenuRespDTO convertToRespDTO(MenuDO menuDO);

    MenuDO convertToDO(MenuInsertReqDTO reqDTO);

    MenuDO convertToDO (MenuUpdateReqDTO reqDTO);

    BasicMenuInfoRespDTO convertToInfoRespDTO(MenuDO menuDO);

    MenuDetailRespDTO convertToDetailRespDTO(MenuDO menuDO);
}
