package org.oswh.sherly.manager.quartz;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogPageReqDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogPageRespDTO;
import org.oswh.sherly.controller.quartz.dto.ScheduleTaskLogRespDTO;
import org.oswh.sherly.dao.quartz.ScheduleTaskLogDao;
import org.oswh.sherly.model.ScheduleTaskLogDO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author 谷子毅
 * @date 2022/12/5
 */
@Service
public class ScheduleTaskLogManager {

    @Resource
    private ScheduleTaskLogDao scheduleTaskLogDao;

    public PageResult<ScheduleTaskLogPageRespDTO> listPage(ScheduleTaskLogPageReqDTO dto) {
        Page<ScheduleTaskLogDO> page = scheduleTaskLogDao.listPage(dto);
        List<ScheduleTaskLogPageRespDTO> result = page.getRecords().stream().map(e -> {
            ScheduleTaskLogPageRespDTO vo = new ScheduleTaskLogPageRespDTO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).collect(Collectors.toList());
        return PageResult.build(result, page.getTotal());
    }


    public ScheduleTaskLogRespDTO getOne(Long scheduleTaskLogId) {
        ScheduleTaskLogDO scheduleTaskLogDO = scheduleTaskLogDao.getById(scheduleTaskLogId);
        ScheduleTaskLogRespDTO vo = new ScheduleTaskLogRespDTO();
        BeanUtils.copyProperties(scheduleTaskLogDO, vo);
        return vo;
    }
}
