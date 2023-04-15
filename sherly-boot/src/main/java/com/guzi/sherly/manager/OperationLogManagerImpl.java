package com.guzi.sherly.manager;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guzi.sherly.admin.user.dao.UserDao;
import com.guzi.sherly.admin.user.dto.UserSelectReqDTO;
import com.guzi.sherly.admin.user.model.UserDO;
import com.guzi.sherly.common.model.PageResult;
import com.guzi.sherly.modules.log.dao.OperationLogDao;
import com.guzi.sherly.modules.log.dto.OperationLogPageReqDTO;
import com.guzi.sherly.modules.log.dto.OperationLogPageRespDTO;
import com.guzi.sherly.modules.log.dto.OperationLogRespDTO;
import com.guzi.sherly.modules.log.model.OperationLogDO;
import com.guzi.sherly.modules.log.service.OperationLogManager;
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
    private OperationLogDao operationLogDao;

    @Resource
    private UserDao userDao;

    @Override
    public void saveOne(OperationLogDO operationLogDO) {
        operationLogDao.save(operationLogDO);
    }

    @Override
    public PageResult<OperationLogPageRespDTO> listPage(OperationLogPageReqDTO dto) {
        if (StrUtil.isNotBlank(dto.getRealName())) {
            UserSelectReqDTO userSelectReqDTO = new UserSelectReqDTO();
            userSelectReqDTO.setRealName(dto.getRealName());
            List<Long> userIds = userDao.listAll(userSelectReqDTO).stream().map(UserDO::getUserId).collect(Collectors.toList());
            dto.setUserIds(userIds);
        }
        Page<OperationLogDO> page = operationLogDao.listPage(dto);
        List<Long> userIds = page.getRecords().stream().map(OperationLogDO::getCreateUserId).collect(Collectors.toList());
        Map<Long, String> userMap = userDao.listByIds(userIds).stream().collect(Collectors.toMap(UserDO::getUserId, UserDO::getRealName));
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
        OperationLogDO log = operationLogDao.getById(logId);
        OperationLogRespDTO vo = new OperationLogRespDTO();
        BeanUtils.copyProperties(log, vo);
        return vo;
    }

    @Override
    public void removeAll() {
        operationLogDao.removeAll();
    }
}
