package com.guzi.sherly.modules.log.service;

import com.guzi.sherly.common.model.PageResult;
import com.guzi.sherly.modules.log.dto.OperationLogPageReqDTO;
import com.guzi.sherly.modules.log.dto.OperationLogPageRespDTO;
import com.guzi.sherly.modules.log.dto.OperationLogRespDTO;
import com.guzi.sherly.modules.log.model.OperationLogDO;
import org.springframework.scheduling.annotation.Async;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
public interface OperationLogManager {

    /**
     * 日志记录
     * @param operationLogDO
     */
    @Async
    void saveOne(OperationLogDO operationLogDO);

    /**
     * 日志分页
     * @param dto
     * @return
     */
    PageResult<OperationLogPageRespDTO> listPage(OperationLogPageReqDTO dto);

    /**
     * 日志详情
     * @param logId
     * @return
     */
    OperationLogRespDTO getOne(Long logId);

    /**
     * 日志清空
     */
    void removeAll();
}
