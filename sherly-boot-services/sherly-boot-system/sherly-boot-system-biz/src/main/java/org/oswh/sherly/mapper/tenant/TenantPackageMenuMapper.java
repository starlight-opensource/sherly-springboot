package org.oswh.sherly.mapper.tenant;

import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.model.TenantPackageMenuDO;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Repository
public interface TenantPackageMenuMapper extends SherlyMapper<TenantPackageMenuDO> {
    /**
     * 根据租户套餐id删除租户套餐菜单
     * @param tenantPackageId
     */
    default void removeMenuById(String tenantPackageId) {
        delete(new SherlyLambdaQueryWrapper<TenantPackageMenuDO>()
                .eq(TenantPackageMenuDO::getTenantPackageId, tenantPackageId));
    }

    /**
     * 根据租户套餐id查询租户套餐菜单
     * @param tenantPackageId
     * @return
     */
    default List<TenantPackageMenuDO> listByTenantPackageId(String tenantPackageId) {
        return selectList(TenantPackageMenuDO::getTenantPackageId, tenantPackageId);
    }
}
