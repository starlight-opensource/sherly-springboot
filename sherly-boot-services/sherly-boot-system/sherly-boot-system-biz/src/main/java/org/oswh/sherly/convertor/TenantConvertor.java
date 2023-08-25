package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.login.dto.LoginTenantRespDTO;
import org.oswh.sherly.model.TenantDO;

@Mapper
public interface TenantConvertor {
    TenantConvertor INSTANCE = Mappers.getMapper(TenantConvertor.class);

    @Mapping(target = "tenantName", source = "name")
    LoginTenantRespDTO tenantToLoginTenantRespDTO(TenantDO tenantDO);
}
