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

    OperationLogConvertor OperationLogConvertor = Mappers.getMapper(OperationLogConvertor.class);

    OperationLogPageRespDTO convertToPageRespDTO(OperationLogDO operationLogDO);

    OperationLogRespDTO convertToLogRespDTO(OperationLogDO operationLogDO);

}
