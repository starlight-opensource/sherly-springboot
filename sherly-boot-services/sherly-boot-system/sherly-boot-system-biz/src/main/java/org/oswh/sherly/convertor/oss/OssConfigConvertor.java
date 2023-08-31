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

    OssConfigConvertor OssConfigConvertor = Mappers.getMapper(OssConfigConvertor.class);

    @Mapping(target = "config", ignore = true)
    OssConfigRespDTO convertToRespDTO(OssConfigDO ossConfigDO);

    @Mapping(target = "config", ignore = true)
    OssConfigDO convertToDO(OssConfigInsertReqDTO reqDTO);

    @Mapping(target = "config", ignore = true)
    OssConfigDO convertToDO(OssConfigUpdateReqDTO reqDTO);

}
