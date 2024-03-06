package org.oswh.sherly.manager;

import org.oswh.sherly.controller.dto.EmailConfigReqDTO;
import org.oswh.sherly.controller.dto.EmailConfigRespDTO;
import org.oswh.sherly.controller.dto.EmailSendReqDTO;

/**
 * @author 谷子毅
 * @date 2022/6/8
 */
public interface EmailManager {

    EmailConfigRespDTO getOne();

    void saveOrUpdate(EmailConfigReqDTO dto);

    void send(EmailSendReqDTO dto);
}
