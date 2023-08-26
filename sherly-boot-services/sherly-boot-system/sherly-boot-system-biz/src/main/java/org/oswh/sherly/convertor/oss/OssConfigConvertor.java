package org.oswh.sherly.convertor.oss;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.common.modules.oss.client.OssClientConfig;
import org.oswh.sherly.controller.oss.dto.OssConfigInsertReqDTO;
import org.oswh.sherly.controller.oss.dto.OssConfigRespDTO;
import org.oswh.sherly.controller.oss.dto.OssConfigUpdateReqDTO;
import org.oswh.sherly.model.OssConfigDO;

import java.util.HashMap;
import java.util.Map;

@Mapper
public interface OssConfigConvertor {

    OssConfigConvertor INSTANCE = Mappers.getMapper(OssConfigConvertor.class);

    @Mapping(target = "config", expression = "java(OssConfigConvertor.INSTANCE.toMap(ossConfigDO.getConfig()))")
    OssConfigRespDTO convertToRespDTO(OssConfigDO ossConfigDO);


    @Mapping(target = "config", expression = "java(OssConfigConvertor.INSTANCE.toOssClientConfig(reqDTO.getConfig()))")
    OssConfigDO convertToDO(OssConfigInsertReqDTO reqDTO);

    @Mapping(target = "config", expression = "java(OssConfigConvertor.INSTANCE.toOssClientConfig(reqDTO.getConfig()))")
    OssConfigDO convertToDO(OssConfigUpdateReqDTO reqDTO);

    //将对象转化为Map
    default Map<String, Object> toMap(OssClientConfig ossClientConfig) {
        if (ossClientConfig == null) {
            return null;
        }
        Map<String, Object> map = new HashMap<>();
        map.put("accessKey", ossClientConfig.getAccessKey());
        map.put("accessSecret", ossClientConfig.getAccessSecret());
        map.put("bucket", ossClientConfig.getBucket());
        map.put("domainName", ossClientConfig.getDomainName());
        map.put("endpoint", ossClientConfig.getEndpoint());
        map.put("region", ossClientConfig.getRegion());

        return map;
    }

    //将Map转化为对象
    default OssClientConfig toOssClientConfig(Map<String, Object> map) {
        OssClientConfig ossClientConfig = new OssClientConfig();
        ossClientConfig.setEndpoint((String) map.get("endpoint"));
        ossClientConfig.setAccessKey((String) map.get("accessKey"));
        ossClientConfig.setBucket((String) map.get("bucket"));
        ossClientConfig.setDomainName((String) map.get("domainName"));
        ossClientConfig.setRegion((String) map.get("region"));
        ossClientConfig.setAccessSecret((String) map.get("accessSecret"));

        return ossClientConfig;
    }


}
