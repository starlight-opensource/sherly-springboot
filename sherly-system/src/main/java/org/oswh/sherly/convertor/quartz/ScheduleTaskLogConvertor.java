package org.oswh.sherly.convertor.quartz;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogRespDTO;
import org.oswh.sherly.model.ScheduleTaskLogDO;

/**
 * @author 孙泽文
 * @date 2023/8/25
 */
@Mapper
public interface ScheduleTaskLogConvertor {

    ScheduleTaskLogConvertor ScheduleTaskLogConvertor = Mappers.getMapper(ScheduleTaskLogConvertor.class);

    ScheduleTaskLogRespDTO convertToRespDTO (ScheduleTaskLogDO scheduleTaskLogDO);
}
