package org.oswh.sherly.dao.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.mapper.user.AccountUserMapper;
import org.oswh.sherly.model.AccountUserDO;
import org.springframework.stereotype.Service;

/**
 * @author 谷子毅
 * @date 2022/4/27
 */
@Service
public class AccountUserDao extends SherlyServiceImpl<AccountUserMapper, AccountUserDO> {

    /**
     * 根据手机号查询账户用户数据
     * @param phone
     * @return
     */
    public AccountUserDO getByPhone(String phone) {
        LambdaQueryWrapper<AccountUserDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountUserDO::getPhone, phone);
        return this.getOne(wrapper, false);
    }
}
