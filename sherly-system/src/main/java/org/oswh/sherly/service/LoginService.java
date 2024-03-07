package org.oswh.sherly.service;

import org.oswh.sherly.controller.dto.LoginReqDTO;
import org.oswh.sherly.controller.dto.LoginRespDTO;
import org.oswh.sherly.controller.dto.LoginTenantRespDTO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
public interface LoginService {

    LoginRespDTO login(LoginReqDTO dto, HttpServletRequest request);

    void logout();

    List<LoginTenantRespDTO> availableList(String phone);

    void loginChange(String tenantCode, HttpServletRequest request);

    List<LoginTenantRespDTO> availableListCheck(LoginReqDTO dto);

}
