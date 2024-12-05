package cn.starlightsoftware.sherly.constants;

/**
 * @author 谷子毅
 */
public class RedisKeyConstants {

    /**
     * 用户登录信息
     * {租户前缀}_{租户编号}:login:{用户编号}:{登录时间戳}
     */
    public static final String LOGIN_TEMPLATE = "%s_%s:login:%s:%d";

}
