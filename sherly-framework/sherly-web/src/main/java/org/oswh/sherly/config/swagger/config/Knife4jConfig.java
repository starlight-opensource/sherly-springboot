package org.oswh.sherly.config.swagger.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.Data;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 谷子毅
 * @date 2024/7/5
 */
@Data
@Configuration
public class Knife4jConfig {

    @Value("${spring.application.name}-api")
    private String title;

    @Value("${sherly.info.version}")
    private String version;

    @Bean
    public GroupedOpenApi userApi() {
        String[] paths = {"/admin-api/**", "/api-api/**"};
        return GroupedOpenApi.builder()
                .group("default")
                .pathsToMatch(paths)
                .addOperationCustomizer((operation, handlerMethod) -> operation
                        .addParametersItem(createParameter()))
                .build();
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(title)
                        .version(version)
                );
    }

    public Parameter createParameter() {
        return new Parameter()
                .name("token")
                .description("访问令牌")
                .in(String.valueOf(SecurityScheme.In.HEADER))
                .schema(new StringSchema().name("token").description("访问令牌"))
                .required(false);
    }

}
