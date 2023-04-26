package org.oswh.sherly.mapper.user;

import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.model.AccountUserDO;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/4/27
 */
@Repository
public interface AccountUserMapper extends SherlyMapper<AccountUserDO> {
    default AccountUserDO getByPhone(String phone) {
        return selectOne(AccountUserDO::getPhone, phone);
    }
}
