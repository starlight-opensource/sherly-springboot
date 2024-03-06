package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.dto.EmailConfigReqDTO;
import org.oswh.sherly.controller.dto.EmailConfigRespDTO;
import org.oswh.sherly.model.EmailConfigDO;

@Mapper
public interface EmailConfigConvertor {
    EmailConfigConvertor EmailConfigConvertor = Mappers.getMapper(EmailConfigConvertor.class);

    EmailConfigRespDTO convertToRespDTO(EmailConfigDO emailConfigDO);

    EmailConfigDO convertToDO(EmailConfigReqDTO reqDTO);
}
