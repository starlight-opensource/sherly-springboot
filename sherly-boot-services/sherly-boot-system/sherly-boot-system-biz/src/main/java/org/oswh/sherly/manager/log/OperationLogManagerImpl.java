package org.oswh.sherly.manager.log;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.model.PageResult;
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
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
            OperationLogPageRespDTO vo = new OperationLogPageRespDTO();
            BeanUtils.copyProperties(e, vo);
            vo.setOperateUser(userMap.get(e.getCreateUserId()));
            return vo;
        }).collect(Collectors.toList());

        return PageResult.build(result, page.getTotal());
    }

    @Override
    public OperationLogRespDTO getOne(Long logId) {
        OperationLogDO log = operationLogMapper.selectById(logId);
        OperationLogRespDTO vo = new OperationLogRespDTO();
        BeanUtils.copyProperties(log, vo);
        return vo;
    }

    @Override
    public void removeAll() {
        operationLogMapper.removeAll();
    }
}
