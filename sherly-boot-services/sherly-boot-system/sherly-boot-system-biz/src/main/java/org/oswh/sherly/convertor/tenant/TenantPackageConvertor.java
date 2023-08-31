package org.oswh.sherly.convertor.tenant;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.tenant.dto.TenantPackageInsertReqDTO;
import org.oswh.sherly.controller.tenant.dto.TenantPackageRespDTO;
import org.oswh.sherly.controller.tenant.dto.TenantPackageSelectRespDTO;
import org.oswh.sherly.controller.tenant.dto.TenantPackageUpdateReqDTO;
import org.oswh.sherly.model.TenantPackageDO;

import java.util.List;

/**
 * @author 孙泽文
 * @date 2023/8/25
 */
@Mapper
public interface TenantPackageConvertor {

    TenantPackageConvertor TenantPackageConvertor = Mappers.getMapper(TenantPackageConvertor.class);

    TenantPackageDO convertToDO (TenantPackageInsertReqDTO reqDTO);

    TenantPackageDO convertToDO (TenantPackageUpdateReqDTO reqDTO);

    List<TenantPackageSelectRespDTO> convertToSelectRespDTO (List<TenantPackageDO> list);

    TenantPackageRespDTO convertToRespDTO (TenantPackageDO tenantPackageDO);

}
