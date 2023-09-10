package org.oswh.sherly.manager.log;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.controller.log.dto.OperationLogDeleteReqDTO;
import org.oswh.sherly.controller.log.dto.OperationLogPageReqDTO;
import org.oswh.sherly.controller.log.dto.OperationLogPageRespDTO;
import org.oswh.sherly.controller.log.dto.OperationLogRespDTO;
import org.oswh.sherly.controller.user.dto.UserSelectReqDTO;
import org.oswh.sherly.controller.user.dto.UserSelectRespDTO;
import org.oswh.sherly.mapper.log.OperationLogMapper;
import org.oswh.sherly.mapper.user.UserMapper;
import org.oswh.sherly.model.OperationLogDO;
import org.oswh.sherly.model.UserDO;
import org.oswh.sherly.other.log.service.OperationLogManager;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.oswh.sherly.convertor.log.OperationLogConvertor.OperationLogConvertor;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
@Service
public class OperationLogManagerImpl implements OperationLogManager {

    @Resource
    private OperationLogMapper operationLogMapper;

    @Resource
    private UserMapper userMapper;

    @Override
    public void saveOne(OperationLogDO operationLogDO) {
        operationLogMapper.insert(operationLogDO);
    }

    @Override
    public PageResult<OperationLogPageRespDTO> listPage(OperationLogPageReqDTO dto) {
        if (StrUtil.isNotBlank(dto.getRealName())) {
            UserSelectReqDTO userSelectReqDTO = new UserSelectReqDTO();
            userSelectReqDTO.setRealName(dto.getRealName());
            List<String> userIds = userMapper.listAll(userSelectReqDTO).stream().map(UserSelectRespDTO::getUserId).collect(Collectors.toList());
            dto.setUserIds(userIds);
        }

        Page<OperationLogDO> page = operationLogMapper.selectPage(dto);

        List<String> userIds = page.getRecords().stream().map(OperationLogDO::getCreateUserId).collect(Collectors.toList());
        Map<String, String> userMap = userMapper.selectBatchIds(userIds).stream().collect(Collectors.toMap(UserDO::getUserId, UserDO::getRealName));
        List<OperationLogPageRespDTO> result = page.getRecords().stream().map(e -> {
            OperationLogPageRespDTO vo = OperationLogConvertor.convertToPageRespDTO(e);
            vo.setOperateUser(userMap.get(e.getCreateUserId()));
            return vo;
        }).collect(Collectors.toList());

        return PageResult.build(result, page.getTotal());
    }

    @Override
    public OperationLogRespDTO getOne(OperationLogDeleteReqDTO dto) {
        String logId = dto.getLogId();
        OperationLogDO log = operationLogMapper.selectById(logId);
        return OperationLogConvertor.convertToLogRespDTO(log);
    }

    @Override
    public void removeAll() {
        operationLogMapper.removeAll();
    }
}
