package org.oswh.sherly.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 谷子毅
 * @date 2024/4/25
 */
@Configuration
public class Knife4jConfig {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${sherly.info.base-package}")
    private String basePackage;

    @Value("${sherly.info.version}")
    private String version;

    @Bean
    public GroupedOpenApi userApi(){
        String[] paths = { "/**" };
        String[] packagedToMatch = { basePackage + ".controller" };
        return GroupedOpenApi.builder()
                .group("default")
                .pathsToMatch(paths)
                .addOperationCustomizer((operation, handlerMethod) -> operation
                        .addParametersItem(createParameter()))
                .packagesToScan(packagedToMatch)
                        .build();
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(applicationName + "-api")
                        .version(version));
    }

    public Parameter createParameter() {
        return new Parameter()
                .name("token")
                .description("token")
                .in(String.valueOf(SecurityScheme.In.HEADER))
                .schema(new StringSchema().name("token").description("token"))
                .required(false);
    }
}
