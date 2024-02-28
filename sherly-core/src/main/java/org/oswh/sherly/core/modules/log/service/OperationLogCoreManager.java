package org.oswh.sherly.core.modules.log.service;


import org.oswh.sherly.core.modules.log.model.OperationLogDO;
import org.springframework.scheduling.annotation.Async;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
public interface OperationLogCoreManager {

    /**
     * 日志记录
     * @param operationLogDO
     */
    @Async
    void saveOne(OperationLogDO operationLogDO);
}
