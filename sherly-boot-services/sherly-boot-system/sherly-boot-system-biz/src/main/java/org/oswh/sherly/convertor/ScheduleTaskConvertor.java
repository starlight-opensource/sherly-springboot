package org.oswh.sherly.convertor;

import org.apache.ibatis.annotations.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskPageRespDTO;
import org.oswh.sherly.model.ScheduleTaskDO;

import java.util.List;

/**
 * @author 孙泽文
 * @date 2023/8/24
 */
@Mapper
public interface ScheduleTaskConvertor {

    ScheduleTaskConvertor INSTANCE = Mappers.getMapper(ScheduleTaskConvertor.class);

    ScheduleTaskPageRespDTO convertToPageRespDTO(ScheduleTaskDO scheduleTask);

    List<ScheduleTaskPageRespDTO> convertToPageRespDTO (List<ScheduleTaskDO> questions);


}
