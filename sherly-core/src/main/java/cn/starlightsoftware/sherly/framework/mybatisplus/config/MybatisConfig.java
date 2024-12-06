package cn.starlightsoftware.sherly.framework.mybatisplus.config;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.starlightsoftware.sherly.framework.security.config.TenantConfig;
import cn.starlightsoftware.sherly.model.BaseDO;
import cn.starlightsoftware.sherly.framework.security.utils.SecurityUtil;
import com.baomidou.mybatisplus.autoconfigure.MybatisPlusProperties;
import com.baomidou.mybatisplus.autoconfigure.MybatisPlusPropertiesCustomizer;
import com.baomidou.mybatisplus.core.config.GlobalConfig;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.core.handlers.MybatisEnumTypeHandler;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.DynamicTableNameInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.apache.ibatis.reflection.MetaObject;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.Resource;

/**
 * @author 谷子毅
 */
@Configuration
@MapperScan(value = "${sherly.info.base-package}" + ".db.mapper")
public class MybatisConfig {

    @Resource
    private TenantConfig tenantConfig;

    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();

        // 分页插件： 因为使用了多数据源，所以去掉了数据库类型以免出错
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor());

        // 动态表名插件：因为使用了多租户，所以需要动态拼接表名
        DynamicTableNameInnerInterceptor dynamicTableNameInnerInterceptor = new DynamicTableNameInnerInterceptor();
        dynamicTableNameInnerInterceptor.setTableNameHandler(((sql, tableName) -> {
            String tenantPrefix = tenantConfig.getTenantPrefix();
            // 1.如果是公用表，去主租户查询
            if (tenantConfig.getIgnoreTables().contains(tableName)) {
                return tenantPrefix + "_" + tenantConfig.getMainTenantId() + "." + tableName;
            }
            // 2.如果指定了操作数据库，那么使用指定的数据库
            if (StrUtil.isNotBlank(SecurityUtil.getOperateTenantId())) {
                return tenantPrefix + "_" + SecurityUtil.getOperateTenantId() + "." + tableName;
            }
            // 3.否则使用当前租户数据库
            return tenantPrefix + "_" + SecurityUtil.getTenantId() + "." + tableName;
        }));
        interceptor.addInnerInterceptor(dynamicTableNameInnerInterceptor);

        return interceptor;
    }

    @Bean
    public MybatisPlusPropertiesCustomizer mybatisPlusPropertiesCustomizer() {
        return properties -> {
            // 关闭banner打印
            GlobalConfig globalConfig = properties.getGlobalConfig();
            globalConfig.setBanner(false);
            // 枚举配置
            MybatisPlusProperties.CoreConfiguration configuration = new MybatisPlusProperties.CoreConfiguration();
            configuration.setDefaultEnumTypeHandler(MybatisEnumTypeHandler.class);
            properties.setConfiguration(configuration);
        };
    }

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer customizer() {
        // 枚举配置
        return builder -> builder.featuresToEnable(SerializationFeature.WRITE_ENUMS_USING_TO_STRING);
    }

    @Bean
    public MetaObjectHandler createMetaObjectHandler() {
        // 自动填充
        return new MetaObjectHandler() {
            @Override
            public void insertFill(MetaObject metaObject) {
                if (ObjUtil.isNotNull(metaObject) && metaObject.getOriginalObject() instanceof BaseDO) {
                    BaseDO BaseDO = (BaseDO) metaObject.getOriginalObject();
                    DateTime now = DateUtil.date();
                    if (ObjUtil.isNull(BaseDO.getCreateTime())) {
                        BaseDO.setCreateTime(now);
                    }
                    if (ObjUtil.isNotNull(SecurityUtil.getLoginUserId()) && ObjUtil.isNull(BaseDO.getCreateUserId())) {
                        BaseDO.setCreateUserId(SecurityUtil.getLoginUserId());
                    }
                    if (ObjUtil.isNull(BaseDO.getUpdateTime())) {
                        BaseDO.setUpdateTime(now);
                    }
                    if (ObjUtil.isNotNull(SecurityUtil.getLoginUserId()) && ObjUtil.isNull(BaseDO.getUpdateUserId())) {
                        BaseDO.setUpdateUserId(SecurityUtil.getLoginUserId());
                    }
                }
            }

            @Override
            public void updateFill(MetaObject metaObject) {
                if (ObjUtil.isNotNull(metaObject) && metaObject.getOriginalObject() instanceof BaseDO) {
                    BaseDO BaseDO = (BaseDO) metaObject.getOriginalObject();
                    BaseDO.setUpdateTime(DateUtil.date());
                    BaseDO.setUpdateUserId(SecurityUtil.getLoginUserId());
                }
            }
        };
    }


}
