package org.oswh.sherly.manager.quartz;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.SneakyThrows;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskInsertReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskPageReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskPageRespDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskUpdateReqDTO;
import org.oswh.sherly.dao.quartz.ScheduleTaskDao;
import org.oswh.sherly.model.ScheduleTaskDO;
import org.oswh.sherly.other.quartz.util.ScheduleTaskUtil;
import org.quartz.Scheduler;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.enums.UsableEnum.DISABLE;
import static org.oswh.sherly.common.enums.UsableEnum.ENABLE;
import static org.oswh.sherly.other.quartz.util.ScheduleTaskUtil.getJobKey;

/**
 * @author 谷子毅
 * @date 2022/12/5
 */
@Service
public class ScheduleTaskManager {

    @Resource
    private ScheduleTaskDao scheduleTaskDao;

    @Resource
    private Scheduler scheduler;

    /**
     * 项目启动时，从数据库查出所有定时任务并初始化
     */
    @PostConstruct
    @SneakyThrows
    public void init() {
        List<ScheduleTaskDO> list = scheduleTaskDao.list();
        for (ScheduleTaskDO scheduleTaskDO : list) {
            ScheduleTaskUtil.createScheduleTaskJob(scheduler, scheduleTaskDO);
        }
    }


    /**
     * 定时任务分页
     * @param dto
     * @return
     */
    public PageResult<ScheduleTaskPageRespDTO> listPage(ScheduleTaskPageReqDTO dto) {
        Page<ScheduleTaskDO> page = scheduleTaskDao.listPage(dto);

        List<ScheduleTaskPageRespDTO> result = page.getRecords().stream().map(e -> {
            ScheduleTaskPageRespDTO scheduleTaskPageRespDTO = new ScheduleTaskPageRespDTO();
            BeanUtils.copyProperties(e, scheduleTaskPageRespDTO);
            return scheduleTaskPageRespDTO;
        }).collect(Collectors.toList());

        return PageResult.build(result, page.getTotal());
    }

    /**
     * 定时任务新增
     * @param dto
     */
    public void saveOne(ScheduleTaskInsertReqDTO dto) {
        ScheduleTaskDO scheduleTaskDO = new ScheduleTaskDO();
        BeanUtils.copyProperties(dto, scheduleTaskDO);
        scheduleTaskDao.save(scheduleTaskDO);
        ScheduleTaskUtil.createScheduleTaskJob(scheduler, scheduleTaskDO);
    }

    /**
     * 定时任务执行一次
     * @param scheduleTaskId
     */
    @SneakyThrows
    public void runOnce(Long scheduleTaskId) {
        scheduler.triggerJob(getJobKey(scheduleTaskId));
    }

    /**
     * 定时任务删除
     * @param scheduleTaskId
     */
    @SneakyThrows
    public void removeOne(Long scheduleTaskId) {
        scheduleTaskDao.removeById(scheduleTaskId);
        scheduler.deleteJob(getJobKey(scheduleTaskId));
    }

    /**
     * 定时任务更新
     * @param dto
     */
    @SneakyThrows
    public void updateOne(ScheduleTaskUpdateReqDTO dto) {
        ScheduleTaskDO scheduleTaskDO = new ScheduleTaskDO();
        BeanUtils.copyProperties(dto, scheduleTaskDO);
        scheduleTaskDao.updateById(scheduleTaskDO);
        scheduler.deleteJob(getJobKey(dto.getScheduleTaskId()));
        ScheduleTaskUtil.createScheduleTaskJob(scheduler, scheduleTaskDO);
    }

    /**
     * 定时任务禁用/启用
     * @param scheduleTaskId
     * @param enable
     */
    @SneakyThrows
    public void enableOne(Long scheduleTaskId, UsableEnum enable) {
        scheduleTaskDao.enableOne(scheduleTaskId, enable);
        if (enable == ENABLE) {
            scheduler.resumeJob(getJobKey(scheduleTaskId));
        } else if (enable == DISABLE) {
            scheduler.pauseJob(getJobKey(scheduleTaskId));
        }
    }
}
