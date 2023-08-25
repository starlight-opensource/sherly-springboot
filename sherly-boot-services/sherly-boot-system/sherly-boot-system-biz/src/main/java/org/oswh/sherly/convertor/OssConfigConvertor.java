package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.oss.dto.OssConfigInsertReqDTO;
import org.oswh.sherly.controller.oss.dto.OssConfigRespDTO;
import org.oswh.sherly.controller.oss.dto.OssConfigUpdateReqDTO;
import org.oswh.sherly.mapper.oss.OssConfigMapper;
import org.oswh.sherly.model.OssConfigDO;

@Mapper
public interface OssConfigConvertor {
    OssConfigConvertor INSTANCE = Mappers.getMapper(OssConfigConvertor.class);

    @Mapping(target = "config", ignore = true)
    OssConfigRespDTO ossConfigDOToOssConfigRespDTO(OssConfigDO ossConfigDO);

    @Mapping(target = "usable", constant = "0")
    @Mapping(target = "config", expression = "java(parseConfig(dto.getConfig()))")
    OssConfigDO ossConfigInsertReqDTOToOssConfigDO(OssConfigInsertReqDTO dto);

    @Mapping(target = "config", expression = "java(parseConfig(dto.getConfig()))")
    OssConfigDO ossConfigUpdateReqDTOToOssConfigDO(OssConfigUpdateReqDTO dto);

}
