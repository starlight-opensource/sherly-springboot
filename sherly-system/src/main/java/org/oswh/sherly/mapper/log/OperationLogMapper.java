package org.oswh.sherly.mapper.log;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Delete;
import org.oswh.sherly.controller.log.dto.OperationLogPageReqDTO;
import org.oswh.sherly.core.modules.log.model.OperationLogDO;
import org.oswh.sherly.core.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.core.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
@Repository
public interface OperationLogMapper extends SherlyMapper<OperationLogDO> {
    default Page<OperationLogDO> selectPage(OperationLogPageReqDTO dto) {
        return selectPage(dto, new SherlyLambdaQueryWrapper<OperationLogDO>()
                .eqIfExist(OperationLogDO::getType, dto.getType())
                .inIfExist(OperationLogDO::getCreateUserId, dto.getUserIds())
                .eqIfExist(OperationLogDO::getRequestMethod, dto.getRequestMethod())
                .likeIfExist(OperationLogDO::getUri, dto.getUri())
                .betweenIfExist(OperationLogDO::getDuration, dto.getBeginDuration(), dto.getEndDuration())
                .betweenIfExist(OperationLogDO::getCreateTime, dto.getBeginTime(), dto.getEndTime())
                .orderByDesc(OperationLogDO::getLogId));
    }

    /**
     * 清空日志表
     */
    @Delete("truncate table sys_operation_log")
    void removeAll();
}
