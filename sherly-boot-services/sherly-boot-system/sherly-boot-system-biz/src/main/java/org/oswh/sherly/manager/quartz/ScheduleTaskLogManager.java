package org.oswh.sherly.manager.quartz;

import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogPageReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogPageRespDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogRespDTO;
import org.oswh.sherly.convertor.quartz.ScheduleTaskLogConvertor;
import org.oswh.sherly.mapper.quartz.ScheduleTaskLogMapper;
import org.oswh.sherly.model.ScheduleTaskLogDO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static org.oswh.sherly.convertor.quartz.ScheduleTaskLogConvertor.*;

/**
 * @author 谷子毅
 * @date 2022/12/5
 */
@Service
public class ScheduleTaskLogManager {

    @Resource
    private ScheduleTaskLogMapper scheduleTaskLogMapper;

    public PageResult<ScheduleTaskLogPageRespDTO> listPage(ScheduleTaskLogPageReqDTO dto) {
        return scheduleTaskLogMapper.listPage(dto);
    }

    public ScheduleTaskLogRespDTO getOne(Long scheduleTaskLogId) {
        ScheduleTaskLogDO scheduleTaskLogDO = scheduleTaskLogMapper.selectById(scheduleTaskLogId);
        return ScheduleTaskLogConvertor.convertToRespDTO(scheduleTaskLogDO);
    }
}
