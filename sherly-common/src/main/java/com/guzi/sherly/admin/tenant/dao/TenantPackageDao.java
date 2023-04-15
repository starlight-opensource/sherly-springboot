package com.guzi.sherly.admin.tenant.dao;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guzi.sherly.admin.tenant.dto.TenantPackagePageReqDTO;
import com.guzi.sherly.admin.tenant.dto.TenantPackageSelectReqDTO;
import com.guzi.sherly.admin.tenant.mapper.TenantPackageMapper;
import com.guzi.sherly.admin.tenant.model.TenantPackageDO;
import com.guzi.sherly.common.enums.UsableEnum;
import com.guzi.sherly.modules.mybatisplus.service.SherlyServiceImpl;
import com.guzi.sherly.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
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
