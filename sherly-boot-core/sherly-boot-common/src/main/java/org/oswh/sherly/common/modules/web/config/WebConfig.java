package org.oswh.sherly.common.modules.web.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author 谷子毅
 * @date 2023/9/8
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {

        // 所有controller的url前面加个"/api"
        AntPathMatcher antPathMatcher = new AntPathMatcher(".");
        configurer.addPathPrefix("api", clazz -> clazz.isAnnotationPresent(RestController.class) && antPathMatcher.match("**.controller.**", clazz.getPackage().getName()));

    }
}
