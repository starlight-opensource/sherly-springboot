package org.oswh.sherly.other.log.service;

import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.controller.log.dto.OperationLogDeleteReqDTO;
import org.oswh.sherly.controller.log.dto.OperationLogPageReqDTO;
import org.oswh.sherly.controller.log.dto.OperationLogPageRespDTO;
import org.oswh.sherly.controller.log.dto.OperationLogRespDTO;
import org.oswh.sherly.model.OperationLogDO;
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
    OperationLogRespDTO getOne(OperationLogDeleteReqDTO dto);

    /**
     * 日志清空
     */
    void removeAll();
}
