package org.oswh.sherly.dao.log;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.log.dto.LoginLogPageReqDTO;
import org.oswh.sherly.mapper.login.LoginLogMapper;
import org.oswh.sherly.model.LoginLogDO;
import org.springframework.stereotype.Service;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
@Service
public class LoginLogDao extends SherlyServiceImpl<LoginLogMapper, LoginLogDO> {

    /**
     * 日志分页
     * @param dto
     * @return
     */
    public Page<LoginLogDO> listPage(LoginLogPageReqDTO dto) {
        SherlyLambdaQueryWrapper<LoginLogDO> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper
                .eqIfExist(LoginLogDO::getType, dto.getType())
                .eqIfExist(LoginLogDO::getResult, dto.getResult())
                .likeIfExist(LoginLogDO::getUsername, dto.getUsername())
                .betweenIfExist(LoginLogDO::getCreateTime, dto.getBeginTime(), dto.getEndTime())
                .orderByDesc(LoginLogDO::getLogId);
        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
    }

    public void removeAll() {
        this.baseMapper.removeAll();
    }
}
