package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.dto.TenantPackageInsertReqDTO;
import org.oswh.sherly.controller.dto.TenantPackageRespDTO;
import org.oswh.sherly.controller.dto.TenantPackageSelectRespDTO;
import org.oswh.sherly.controller.dto.TenantPackageUpdateReqDTO;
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
