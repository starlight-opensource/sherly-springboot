package org.oswh.sherly.mapper.login;

import org.apache.ibatis.annotations.Delete;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.log.dto.LoginLogPageReqDTO;
import org.oswh.sherly.controller.log.dto.LoginLogPageRespDTO;
import org.oswh.sherly.model.LoginLogDO;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
@Repository
public interface LoginLogMapper extends SherlyMapper<LoginLogDO> {
    /**
     * 登录日志分页
     * @param dto
     * @return
     */
    default PageResult<LoginLogPageRespDTO> selectPage(LoginLogPageReqDTO dto) {
        return selectPage(dto, LoginLogPageRespDTO.class,  new SherlyLambdaQueryWrapper<LoginLogDO>()
                .eqIfExist(LoginLogDO::getType, dto.getType())
                .eqIfExist(LoginLogDO::getResult, dto.getResult())
                .likeIfExist(LoginLogDO::getUsername, dto.getUsername())
                .betweenIfExist(LoginLogDO::getCreateTime, dto.getBeginTime(), dto.getEndTime())
                .orderByDesc(LoginLogDO::getLogId));
    }

    /**
     * 清空日志表
     */
    @Delete("truncate table sys_login_log")
    void removeAll();
}
