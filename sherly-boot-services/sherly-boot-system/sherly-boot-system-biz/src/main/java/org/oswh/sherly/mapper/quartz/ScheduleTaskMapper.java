package org.oswh.sherly.mapper.quartz;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskPageReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskPageRespDTO;
import org.oswh.sherly.model.ScheduleTaskDO;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/12/5
 */
@Repository
public interface ScheduleTaskMapper extends SherlyMapper<ScheduleTaskDO> {

    default Page<ScheduleTaskDO> listPage(ScheduleTaskPageReqDTO dto) {
        return selectPage(dto, null);
    }

    default void enableOne(String scheduleTaskId, UsableEnum usable) {
        update(new LambdaUpdateWrapper<ScheduleTaskDO>()
                .set(ScheduleTaskDO::getUsable, usable)
                .eq(ScheduleTaskDO::getScheduleTaskId, scheduleTaskId));
    }
}
