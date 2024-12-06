package cn.starlightsoftware.sherly.framework.security.config;

import cn.hutool.core.collection.CollUtil;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 * @author 谷子毅
 */
@Data
@Component
@ConfigurationProperties(prefix = "sherly.tenant")
public class TenantConfig {

    private String tenantPrefix;

    private String mainTenantId;

    private Set<String> ignoreTables = CollUtil.newHashSet();

}
