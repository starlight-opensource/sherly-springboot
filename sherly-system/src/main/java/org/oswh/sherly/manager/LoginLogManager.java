package org.oswh.sherly.manager;

import org.oswh.sherly.controller.dto.LoginLogPageReqDTO;
import org.oswh.sherly.controller.dto.LoginLogPageRespDTO;
import org.oswh.sherly.controller.enums.LoginResultEnum;
import org.oswh.sherly.controller.enums.LoginTypeEnum;
import org.oswh.sherly.core.model.PageResult;

import javax.servlet.http.HttpServletRequest;

/**
 * @author 谷子毅
 * @date 2022/7/14
 */
public interface LoginLogManager {

    PageResult<LoginLogPageRespDTO> listPage(LoginLogPageReqDTO dto);

    void removeAll();

    void saveOne(HttpServletRequest request, String username, LoginResultEnum result, LoginTypeEnum type);

}
