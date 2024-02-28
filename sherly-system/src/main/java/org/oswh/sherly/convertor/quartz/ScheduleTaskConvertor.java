package org.oswh.sherly.convertor.quartz;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskInsertReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskUpdateReqDTO;
import org.oswh.sherly.model.ScheduleTaskDO;

/**
 * @author 孙泽文
 * @date 2023/8/25
 */
@Mapper
public interface ScheduleTaskConvertor {

    ScheduleTaskConvertor ScheduleTaskConvertor = Mappers.getMapper(ScheduleTaskConvertor.class);

    ScheduleTaskDO convertToDO (ScheduleTaskInsertReqDTO reqDTO);

    ScheduleTaskDO convertToDO (ScheduleTaskUpdateReqDTO reqDTO);
}
