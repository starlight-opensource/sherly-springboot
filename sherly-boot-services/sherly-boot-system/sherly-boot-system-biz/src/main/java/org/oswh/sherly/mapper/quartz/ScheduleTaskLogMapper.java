package org.oswh.sherly.mapper.quartz;

import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogPageReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogPageRespDTO;
import org.oswh.sherly.model.ScheduleTaskLogDO;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/12/5
 */
@Repository
public interface ScheduleTaskLogMapper extends SherlyMapper<ScheduleTaskLogDO> {
    default PageResult<ScheduleTaskLogPageRespDTO> listPage(ScheduleTaskLogPageReqDTO dto) {
        return selectPage(dto, ScheduleTaskLogPageRespDTO.class, new SherlyLambdaQueryWrapper<ScheduleTaskLogDO>()
                .eqIfExist(ScheduleTaskLogDO::getScheduleTaskId, dto.getScheduleTaskId()));
    }
}
