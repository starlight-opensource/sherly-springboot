package org.oswh.sherly.core.constants;

/**
 * redis key 常量
 * @author 谷子毅
 * @date 2022/4/28
 */
public interface RedisKey {

    /** 账户用户信息 【session:UUID】 */
    String SESSION_ID = "session:";

    /** 账户用户信息 【userOnline:UUID】 */
    String USER_ONLINE = "userOnline:";
}
