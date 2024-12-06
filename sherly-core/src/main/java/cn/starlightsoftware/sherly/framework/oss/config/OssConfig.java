package cn.starlightsoftware.sherly.framework.oss.config;

import io.minio.MinioClient;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

/**
 * @author 谷子毅
 */
@Data
@Component
@ConfigurationProperties(prefix = "oss")
public class OssConfig {

    private String endpoint;

    private String accessKey;

    private String accessKeySecret;

    private String bucketName;

    private String staticDomain;

    @Bean
    public MinioClient createFileConfig() {
        return MinioClient.builder()
                .endpoint(endpoint)
                .credentials(accessKey, accessKeySecret)
                .build();
    }

}
