package org.oswh.sherly.mapper.log;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.oswh.sherly.model.OperationLogDO;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
@Repository
public interface OperationLogMapper extends BaseMapper<OperationLogDO> {
    /**
     * 清空日志表
     */
    @Delete("truncate table sys_operation_log")
    void removeAll();
}
