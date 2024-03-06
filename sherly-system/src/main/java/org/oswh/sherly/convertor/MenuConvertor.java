package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.dto.BasicMenuInfoRespDTO;
import org.oswh.sherly.controller.dto.MenuInsertReqDTO;
import org.oswh.sherly.controller.dto.MenuRespDTO;
import org.oswh.sherly.controller.dto.MenuUpdateReqDTO;
import org.oswh.sherly.model.MenuDO;

@Mapper
public interface MenuConvertor {

    MenuConvertor MenuConvertor = Mappers.getMapper(MenuConvertor.class);

    MenuRespDTO convertToRespDTO(MenuDO menuDO);

    MenuDO convertToDO(MenuInsertReqDTO reqDTO);

    MenuDO convertToDO (MenuUpdateReqDTO reqDTO);

    BasicMenuInfoRespDTO convertToInfoRespDTO(MenuDO menuDO);
}
