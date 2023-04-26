package org.oswh.sherly.common.modules.projectconfig.util;

import org.oswh.sherly.common.modules.projectconfig.ProjectProperties;
import org.oswh.sherly.common.modules.projectconfig.SherlyProperties;
import org.oswh.sherly.common.util.SpringContextHolder;

/**
 * springboot全局配置工具
 * @author 谷子毅
 * @date 2022/3/23
 */
public class GlobalPropertiesUtil {

    public final static ProjectProperties PROJECT_PROPERTIES = SpringContextHolder.getBean(ProjectProperties.class);

    public final static SherlyProperties SHERLY_PROPERTIES = SpringContextHolder.getBean(SherlyProperties.class);

}
