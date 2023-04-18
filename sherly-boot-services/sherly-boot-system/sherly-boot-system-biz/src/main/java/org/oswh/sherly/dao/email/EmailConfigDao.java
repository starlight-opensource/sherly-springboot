package org.oswh.sherly.dao.email;

import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.mapper.email.EmailConfigMapper;
import org.oswh.sherly.model.EmailConfigDO;
import org.springframework.stereotype.Service;

/**
 * @author 谷子毅
 * @date 2022/6/8
 */
@Service
public class EmailConfigDao extends SherlyServiceImpl<EmailConfigMapper, EmailConfigDO> {
}
