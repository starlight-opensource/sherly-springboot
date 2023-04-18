package org.oswh.sherly.common.util;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2023/3/16
 */
public class BeanUtils {

    public static <T> T copyBean(Object source, Class<T> targetClass) {
        T target = null;
        try {
            target = targetClass.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        org.springframework.beans.BeanUtils.copyProperties(source, target);
        return target;
    }

    public static <T> List<T> copyList(List<?> sourceList, Class<T> targetClass) {
        int size = sourceList.size();
        List<T> targetList = new ArrayList<>(size);
        T target = null;
        for (Object source : sourceList) {
            try {
                target = targetClass.newInstance();
            } catch (InstantiationException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
            org.springframework.beans.BeanUtils.copyProperties(source, target);
            targetList.add(target);
        }
        return targetList;
    }
}
