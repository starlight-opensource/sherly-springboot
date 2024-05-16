package org.oswh.sherly.utils;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.model.PageQuery;

/**
 * @author 谷子毅
 * @date 2023/3/16
 */
public class SherlyMybatisPlusUtils {

    public static <T> Page<T> getPage(PageQuery pageQuery) {
        return new Page<>(pageQuery.getCurrent(), pageQuery.getSize());
    }

}
