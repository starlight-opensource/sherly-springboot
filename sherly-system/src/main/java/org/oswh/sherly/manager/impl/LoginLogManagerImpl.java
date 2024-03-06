package org.oswh.sherly.manager.impl;

import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import org.oswh.sherly.controller.dto.LoginLogPageReqDTO;
import org.oswh.sherly.controller.dto.LoginLogPageRespDTO;
import org.oswh.sherly.controller.enums.LoginResultEnum;
import org.oswh.sherly.controller.enums.LoginTypeEnum;
import org.oswh.sherly.core.model.PageResult;
import org.oswh.sherly.core.util.IpUtil;
import org.oswh.sherly.manager.LoginLogManager;
import org.oswh.sherly.mapper.LoginLogMapper;
import org.oswh.sherly.model.LoginLogDO;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;

/**
 * @author 谷子毅
 * @date 2024/3/6
 */
@Service
public class LoginLogManagerImpl implements LoginLogManager {

    @Resource
    private LoginLogMapper loginLogMapper;

    /**
     * 日志分页
     * @param dto
     * @return
     */
    @Override
    public PageResult<LoginLogPageRespDTO> listPage(LoginLogPageReqDTO dto) {
        return loginLogMapper.selectPage(dto);
    }

    /**
     * 日志清空
     */
    @Override
    public void removeAll() {
        loginLogMapper.removeAll();
    }

    /**
     * 日志记录
     * @param request
     * @param username
     * @param result
     * @param type
     */
    @Async
    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void saveOne(HttpServletRequest request, String username, LoginResultEnum result, LoginTypeEnum type) {
        LoginLogDO loginLogDO = new LoginLogDO();

        String userAgent = request.getHeader("User-Agent");
        if (userAgent != null) {
            UserAgent agent = UserAgentUtil.parse(userAgent);
            loginLogDO.setOs(agent.getOs().toString());
            loginLogDO.setBrowser(agent.getBrowser().toString());
        }

        String ip = IpUtil.getIp(request);
        String address = IpUtil.getAddress(ip);

        loginLogDO.setIp(ip);
        loginLogDO.setAddress(address);
        loginLogDO.setUsername(username);
        loginLogDO.setType(type);
        loginLogDO.setResult(result);
        loginLogDO.setCreateTime(new Date());

        loginLogMapper.insert(loginLogDO);
    }

}
