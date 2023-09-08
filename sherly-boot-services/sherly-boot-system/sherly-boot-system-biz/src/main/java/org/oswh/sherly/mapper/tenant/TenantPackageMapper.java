package org.oswh.sherly.mapper.tenant;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.tenant.dto.TenantPackagePageReqDTO;
import org.oswh.sherly.controller.tenant.dto.TenantPackagePageRespDTO;
import org.oswh.sherly.controller.tenant.dto.TenantPackageSelectReqDTO;
import org.oswh.sherly.model.TenantPackageDO;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Repository
public interface TenantPackageMapper extends SherlyMapper<TenantPackageDO> {
    default List<TenantPackageDO> listAll(TenantPackageSelectReqDTO dto) {
        return selectList(new SherlyLambdaQueryWrapper<TenantPackageDO>()
                .eqIfExist(TenantPackageDO::getUsable, dto.getUsable()));
    }

    default void usable(String tenantPackageId, UsableEnum usable) {
        update(new LambdaUpdateWrapper<TenantPackageDO>()
                .set(TenantPackageDO::getUsable, usable)
                .eq(TenantPackageDO::getTenantPackageId, tenantPackageId));
    }

    default PageResult<TenantPackagePageRespDTO> listPage(TenantPackagePageReqDTO dto) {
        return selectPage(dto, TenantPackagePageRespDTO.class, new SherlyLambdaQueryWrapper<TenantPackageDO>()
                .likeIfExist(TenantPackageDO::getTenantPackageName, dto.getTenantPackageName()));
    }
}
