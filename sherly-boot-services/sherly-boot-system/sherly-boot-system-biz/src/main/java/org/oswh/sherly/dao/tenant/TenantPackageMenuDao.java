package org.oswh.sherly.dao.tenant;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.mapper.tenant.TenantPackageMenuMapper;
import org.oswh.sherly.model.TenantPackageMenuDO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Service
public class TenantPackageMenuDao extends SherlyServiceImpl<TenantPackageMenuMapper, TenantPackageMenuDO> {
    /**
     * 根据租户套餐id删除租户套餐菜单
     * @param tenantPackageId
     */
    public void removeMenuById(Long tenantPackageId) {
        LambdaQueryWrapper<TenantPackageMenuDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TenantPackageMenuDO::getTenantPackageId, tenantPackageId);
        this.remove(wrapper);
    }

    /**
     * 根据租户套餐id查询租户套餐菜单
     * @param tenantPackageId
     * @return
     */
    public List<TenantPackageMenuDO> listByTenantPackageId(Long tenantPackageId) {
        LambdaQueryWrapper<TenantPackageMenuDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TenantPackageMenuDO::getTenantPackageId, tenantPackageId);
        return this.list(wrapper);
    }
}
