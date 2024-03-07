package org.oswh.sherly.service;

import org.oswh.sherly.controller.dto.UserOnlineSelectReqDTO;
import org.oswh.sherly.controller.dto.UserOnlineSelectRespDTO;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/5/18
 */
public interface UserOnlineService {

    List<UserOnlineSelectRespDTO> listAll(UserOnlineSelectReqDTO dto);

    void forceQuit(String sessionId);

}
