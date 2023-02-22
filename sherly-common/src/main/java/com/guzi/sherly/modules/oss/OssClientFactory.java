package com.guzi.sherly.modules.oss;

import com.guzi.sherly.modules.oss.client.OssClient;
import com.guzi.sherly.modules.oss.client.OssClientConfig;
import com.guzi.sherly.modules.oss.model.AbstractOssClient;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

/**
 * 对象存储服务客户端工厂
 * @author 谷子毅
 * @date 2022/6/27
 */
@Component
public class OssClientFactory {

    /**
     * 客户端容器
     * key: tenantCode
     * value: client
     */
    private final ConcurrentHashMap<String, AbstractOssClient<?>> clients = new ConcurrentHashMap<>();

    /**
     * 获取oss客户端对象
     * @return oss客户端对象
     */
    public com.guzi.sherly.modules.oss.model.OssClient getOssClient(String tenantCode) {
        return clients.get(tenantCode);
    }

    /**
     * 创建oss客户端
     * @param configId 配置id
     * @param type 存储方式
     * @param config oss客户端配置
     * @return 被创建的oss客户端对象
     */
    public AbstractOssClient createOssClient(String tenantCode, Long configId, Integer type, OssClientConfig config) {
        AbstractOssClient client = new OssClient(configId, config);
        client.init();
        clients.put(tenantCode, client);
        return client;
    }

    /**
     * 根据租户代码移除oss客户端对象
     * @param tenantCode 租户代码
     */
    public void removeOssClient(String tenantCode) {
        clients.remove(tenantCode);
    }
}
