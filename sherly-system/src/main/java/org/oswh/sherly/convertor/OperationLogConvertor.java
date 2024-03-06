package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.dto.OperationLogPageRespDTO;
import org.oswh.sherly.controller.dto.OperationLogRespDTO;
import org.oswh.sherly.core.modules.log.model.OperationLogDO;

@Mapper
public interface OperationLogConvertor {

    OperationLogConvertor OperationLogConvertor = Mappers.getMapper(OperationLogConvertor.class);

    OperationLogPageRespDTO convertToPageRespDTO(OperationLogDO operationLogDO);

    OperationLogRespDTO convertToLogRespDTO(OperationLogDO operationLogDO);

}
