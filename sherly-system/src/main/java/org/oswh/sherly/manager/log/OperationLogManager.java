package org.oswh.sherly.manager.log;

import org.oswh.sherly.controller.log.dto.OperationLogPageReqDTO;
import org.oswh.sherly.controller.log.dto.OperationLogPageRespDTO;
import org.oswh.sherly.controller.log.dto.OperationLogRespDTO;
import org.oswh.sherly.core.model.PageResult;
import org.oswh.sherly.core.modules.log.service.OperationLogCoreManager;

/**
 * @author 谷子毅
 * @date 2024/2/28
 */
public interface OperationLogManager extends OperationLogCoreManager {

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
    OperationLogRespDTO getOne(String logId);

    /**
     * 日志清空
     */
    void removeAll();
}
