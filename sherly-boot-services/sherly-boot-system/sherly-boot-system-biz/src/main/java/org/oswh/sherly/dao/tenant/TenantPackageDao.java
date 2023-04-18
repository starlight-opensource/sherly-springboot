package org.oswh.sherly.dao.tenant;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.tenant.dto.TenantPackagePageReqDTO;
import org.oswh.sherly.controller.tenant.dto.TenantPackageSelectReqDTO;
import org.oswh.sherly.mapper.tenant.TenantPackageMapper;
import org.oswh.sherly.model.TenantPackageDO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Service
public class TenantPackageDao extends SherlyServiceImpl<TenantPackageMapper, TenantPackageDO> {

    public IPage<TenantPackageDO> listPage(TenantPackagePageReqDTO dto) {
        SherlyLambdaQueryWrapper<TenantPackageDO> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper.likeIfExist(TenantPackageDO::getTenantPackageName, dto.getTenantPackageName());
        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
    }

    public List<TenantPackageDO> listAll(TenantPackageSelectReqDTO dto) {
        SherlyLambdaQueryWrapper<TenantPackageDO> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper.eqIfExist(TenantPackageDO::getUsable, dto.getUsable());
        return this.list(wrapper);
    }

    public void usable(Long tenantPackageId, UsableEnum usable) {
        LambdaUpdateWrapper<TenantPackageDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(TenantPackageDO::getUsable, usable)
                .eq(TenantPackageDO::getTenantPackageId, tenantPackageId);
        this.update(wrapper);
    }
}
