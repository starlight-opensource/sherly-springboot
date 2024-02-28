package org.oswh.sherly.convertor.emailConfig;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.email.dto.EmailConfigReqDTO;
import org.oswh.sherly.controller.email.dto.EmailConfigRespDTO;
import org.oswh.sherly.model.EmailConfigDO;

@Mapper
public interface EmailConfigConvertor {
    EmailConfigConvertor EmailConfigConvertor = Mappers.getMapper(EmailConfigConvertor.class);

    EmailConfigRespDTO convertToRespDTO(EmailConfigDO emailConfigDO);

    EmailConfigDO convertToDO(EmailConfigReqDTO reqDTO);
}
