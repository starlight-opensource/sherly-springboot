package org.oswh.sherly.common.modules.knife4j.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    private static final Parameter tokenHeader;

    @Bean
    public GroupedOpenApi userApi(){
        String[] paths = { "/**" };
        String[] packagedToMatch = { "org.oswh.sherly.controller" };
        return GroupedOpenApi.builder()
                .group("default")
                .pathsToMatch(paths)
                .addOperationCustomizer((operation, handlerMethod) -> operation
                        .addParametersItem(tokenHeader))
                .packagesToScan(packagedToMatch)
                        .build();
    }
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("sherly后台管理系统")
                        .version("1.0")
                );
    }


    static {
        tokenHeader = new Parameter()
                .name("token")
                .description("token")
                .in(String.valueOf(SecurityScheme.In.HEADER))
                .schema(new StringSchema().name("token").description("token"))
                .required(true);
    }
}
