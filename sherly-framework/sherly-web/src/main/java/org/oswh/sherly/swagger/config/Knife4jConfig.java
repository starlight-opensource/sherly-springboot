package org.oswh.sherly.swagger.config;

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

    @Value("${spring.application.name}")
    private String title;

    @Value("${sherly.info.version}")
    private String version;

    @Bean
    public GroupedOpenApi adminApi() {
        String[] paths = {"/admin-api/**"};
        return GroupedOpenApi.builder()
                .group(title + "-admin-api")
                .pathsToMatch(paths)
                .packagesToScan()
                .addOperationCustomizer((operation, handlerMethod) -> operation
                        .addParametersItem(createParameter()))
                .build();
    }

    @Bean
    public GroupedOpenApi appApi() {
        String[] paths = {"/app-api/**"};
        return GroupedOpenApi.builder()
                .group(title + "-app-api")
                .pathsToMatch(paths)
                .packagesToScan()
                .addOperationCustomizer((operation, handlerMethod) -> operation
                        .addParametersItem(createParameter()))
                .build();
    }

    @Bean
    public GroupedOpenApi rpcApi() {
        String[] paths = {"/rpc-api/**"};
        return GroupedOpenApi.builder()
                .group(title + "-rpc-api")
                .pathsToMatch(paths)
                .packagesToScan()
                .addOperationCustomizer((operation, handlerMethod) -> operation
                        .addParametersItem(createParameter()))
                .build();
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(title + "-api")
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
