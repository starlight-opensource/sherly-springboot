package cn.starlightsoftware.sherly.db.cache;

import cn.hutool.json.JSONUtil;
import cn.starlightsoftware.sherly.framework.security.config.TenantConfig;
import cn.starlightsoftware.sherly.framework.security.entity.LoginUserDetails;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

import static cn.starlightsoftware.sherly.constants.RedisKeyConstants.LOGIN_TEMPLATE;

/**
 * @author 谷子毅
 */
@Repository
public class LoginUserDetailsCache {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Resource
    private TenantConfig tenantConfig;

    public void set(LoginUserDetails loginUser) {
        String key = formatKey(loginUser.getTenantId(), loginUser.getLoginUserId(), loginUser.getLoginTime());
        redisTemplate.opsForValue().set(key, JSONUtil.toJsonStr(loginUser), 6, TimeUnit.HOURS);
    }

    public LoginUserDetails get(String tenantId, String loginUserId, String loginTime) {
        String redisKey = formatKey(tenantId, loginUserId, loginTime);
        return JSONUtil.toBean((String) redisTemplate.opsForValue().get(redisKey), LoginUserDetails.class);
    }

    public void refresh(String tenantId, String loginUserId, String loginTime) {
        String redisKey = formatKey(tenantId, loginUserId, loginTime);
        redisTemplate.expire(redisKey, 6, TimeUnit.HOURS);
    }

    public void delete(String tenantId, String loginUserId, String loginTime) {
        String redisKey = formatKey(tenantId, loginUserId, loginTime);
        redisTemplate.delete(redisKey);
    }

    public String formatKey(String tenantId, String loginUserId, String loginTime) {
        return String.format(LOGIN_TEMPLATE, tenantConfig.getTenantPrefix(), tenantId, loginUserId, loginTime);
    }


}
