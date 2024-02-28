package org.oswh.sherly.convertor.role;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.generic.dto.BasicRoleInfoRespDTO;
import org.oswh.sherly.controller.role.dto.RoleInsertReqDTO;
import org.oswh.sherly.controller.role.dto.RoleRespDTO;
import org.oswh.sherly.controller.role.dto.RoleUpdateReqDTO;
import org.oswh.sherly.model.RoleDO;

/**
 * @author 孙泽文
 * @date 2023/8/25
 */
@Mapper
public interface RoleConvertor {

    RoleConvertor RoleConvertor = Mappers.getMapper(RoleConvertor.class);

    RoleRespDTO convertToRespDTO (RoleDO roleDO);

    RoleDO convertToDO (RoleInsertReqDTO reqDTO);

    RoleDO convertToDO (RoleUpdateReqDTO reqDTO);

    BasicRoleInfoRespDTO convertToInfoRespDTO(RoleDO roleDO);

}
