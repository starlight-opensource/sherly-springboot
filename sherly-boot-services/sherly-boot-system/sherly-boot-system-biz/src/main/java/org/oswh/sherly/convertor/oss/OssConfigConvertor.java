package org.oswh.sherly.convertor.oss;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.oss.dto.OssConfigInsertReqDTO;
import org.oswh.sherly.controller.oss.dto.OssConfigRespDTO;
import org.oswh.sherly.controller.oss.dto.OssConfigUpdateReqDTO;
import org.oswh.sherly.model.OssConfigDO;

@Mapper
public interface OssConfigConvertor {

    OssConfigConvertor INSTANCE = Mappers.getMapper(OssConfigConvertor.class);

    OssConfigRespDTO convertToRespDTO(OssConfigDO ossConfigDO);

    OssConfigDO convertToDO(OssConfigInsertReqDTO reqDTO);

    OssConfigDO convertToDO(OssConfigUpdateReqDTO reqDTO);

}
