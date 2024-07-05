package org.oswh.sherly.security.utils;

import cn.hutool.core.map.MapUtil;
import org.oswh.sherly.security.entity.LoginUserDetails;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class SecurityUtil {

    public static LoginUserDetails getThreadLocalModel() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof LoginUserDetails) {
            return (LoginUserDetails) principal;
        }
        return new LoginUserDetails();
    }

    public static String getUserId() {
        return getThreadLocalModel().getUserId();
    }

    public static String getUsername() {
        return getThreadLocalModel().getUsername();
    }

    public static String getPhone() {
        return getThreadLocalModel().getPhone();
    }

    public static Set<String> getScopes() {
        return getThreadLocalModel().getScopes();
    }

    public static String getDepartmentName() {
        return getThreadLocalModel().getDepartmentName();
    }

    public static String getSessionId() {
        return getThreadLocalModel().getSessionId();
    }

    public static void setOperateTenantCode(String tenantCode) {
        LoginUserDetails threadLocalModel = getThreadLocalModel();
        threadLocalModel.setTenantCode(tenantCode);
        setThreadLocalModel(threadLocalModel);
    }

    public static String getOperateTenantCode() {
        return getThreadLocalModel().getTenantCode();
    }

    public static void clearOperateTenantCode() {
        LoginUserDetails threadLocalModel = getThreadLocalModel();
        threadLocalModel.setTenantCode(null);
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(threadLocalModel, null));
    }

    public static String getTenantCode() {
        return getThreadLocalModel().getTenantCode();
    }

    private static void setThreadLocalModel(LoginUserDetails loginUserDetails) {
        Collection<? extends GrantedAuthority> authorities = SecurityContextHolder.getContext().getAuthentication().getAuthorities();
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(loginUserDetails, null, authorities));
    }

    /**
     * 获取上下文对象，如果不存在则返回 NULL
     * 需要先在 SecurityConstants 中定义常量，如需要临时获取缓存变量 age → String AGE = "age";
     * 用法：Integer age = (Integer)SecurityUtil.getContext(AGE, Integer.class);
     *
     * @param key
     * @return
     */
    public static <T> T getContext(String key, Class<T> type) {
        Map<String, Object> context = getThreadLocalModel().getContext();
        return MapUtil.get(context, key, type);
    }

    /**
     * 设置上下文对象
     * 需要先在 SecurityConstants 中定义常量，如需要临时缓存变量 age → String AGE = "age";
     * 用法：SecurityUtil.setContext(AGE, 18);
     *
     * @param key
     * @param value
     */
    public static void setContext(String key, Object value) {
        Map<String, Object> context = getThreadLocalModel().getContext();
        if (MapUtil.isEmpty(context)) {
            context = new HashMap<>();
        }
        context.put(key, value);
    }

}
