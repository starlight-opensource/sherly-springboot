package cn.starlightsoftware.sherly.framework.oss.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author 谷子毅
 */
@Data
@ConfigurationProperties(prefix = "oss")
public class OssProperties {

    private String endpoint;

    private String accessKey;

    private String accessKeySecret;

    private String bucketName;

    private String staticDomain;

}
