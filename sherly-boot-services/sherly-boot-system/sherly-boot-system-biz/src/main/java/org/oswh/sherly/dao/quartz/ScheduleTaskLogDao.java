package org.oswh.sherly.dao.quartz;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogPageReqDTO;
import org.oswh.sherly.mapper.quartz.ScheduleTaskLogMapper;
import org.oswh.sherly.model.ScheduleTaskLogDO;
import org.springframework.stereotype.Service;

/**
 * @author 谷子毅
 * @date 2022/12/5
 */
@Service
public class ScheduleTaskLogDao extends SherlyServiceImpl<ScheduleTaskLogMapper, ScheduleTaskLogDO> {
    public Page<ScheduleTaskLogDO> listPage(ScheduleTaskLogPageReqDTO dto) {
        SherlyLambdaQueryWrapper<ScheduleTaskLogDO> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper.eqIfExist(ScheduleTaskLogDO::getScheduleTaskId, dto.getScheduleTaskId());
        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
    }
}
