package org.oswh.sherly.convertor.log;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.common.enums.LogTypeEnum;
import org.oswh.sherly.controller.log.dto.OperationLogPageRespDTO;
import org.oswh.sherly.controller.log.dto.OperationLogRespDTO;
import org.oswh.sherly.model.OperationLogDO;

@Mapper
public interface OperationLogConvertor {

    OperationLogConvertor INSTANCE = Mappers.getMapper(OperationLogConvertor.class);

    OperationLogPageRespDTO convertToPageRespDTO(OperationLogDO operationLogDO);

    @Mapping(source = "type", target = "type")
    OperationLogRespDTO convertToRespDTO(OperationLogDO operationLogDO);

    default Integer typeConvertor (LogTypeEnum logTypeEnum){
        int integer;
        switch (logTypeEnum) {
            case NORMAL: integer = 0;
            break;
            case EXCEPTION: integer = 1;
            break;
            default: integer = 0;
        }
        return integer;
    }
}
