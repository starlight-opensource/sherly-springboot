package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.dto.LoginTenantRespDTO;
import org.oswh.sherly.controller.dto.TenantInsertReqDTO;
import org.oswh.sherly.controller.dto.TenantUpdateReqDTO;
import org.oswh.sherly.controller.eo.TenantEO;
import org.oswh.sherly.model.TenantDO;

import java.util.List;

/**
 * @author 孙泽文
 * @date 2023/8/25
 */
@Mapper
public interface TenantConvertor {

    TenantConvertor TenantConvertor = Mappers.getMapper(TenantConvertor.class);

    TenantDO convertToDO (TenantInsertReqDTO reqDTO);

    TenantDO convertToDO (TenantUpdateReqDTO reqDTO);

    LoginTenantRespDTO tenantToLoginTenantRespDTO(TenantDO tenantDO);

    List<TenantEO> convertToListEO(List<TenantDO> list);
}
