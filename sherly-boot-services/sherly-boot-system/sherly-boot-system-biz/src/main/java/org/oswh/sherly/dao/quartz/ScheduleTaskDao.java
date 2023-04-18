package org.oswh.sherly.dao.quartz;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskPageReqDTO;
import org.oswh.sherly.mapper.quartz.ScheduleTaskMapper;
import org.oswh.sherly.model.ScheduleTaskDO;
import org.springframework.stereotype.Service;

/**
 * @author 谷子毅
 * @date 2022/12/5
 */
@Service
public class ScheduleTaskDao extends SherlyServiceImpl<ScheduleTaskMapper, ScheduleTaskDO> {
    /**
     * 定时任务分页
     * @param dto
     * @return
     */
    public Page<ScheduleTaskDO> listPage(ScheduleTaskPageReqDTO dto) {
        SherlyLambdaQueryWrapper<ScheduleTaskDO> wrapper = new SherlyLambdaQueryWrapper<>();
        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
    }

    /**
     * 根据定时任务编号修改可用性
     * @param scheduleTaskId
     * @param enable
     */
    public void enableOne(Long scheduleTaskId, UsableEnum enable) {
        LambdaUpdateWrapper<ScheduleTaskDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(ScheduleTaskDO::getScheduleTaskId, scheduleTaskId)
                .set(ScheduleTaskDO::getUsable, enable);
        this.update(wrapper);
    }
}
