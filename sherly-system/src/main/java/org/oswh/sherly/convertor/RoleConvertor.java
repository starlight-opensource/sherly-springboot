package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.dto.BasicRoleInfoRespDTO;
import org.oswh.sherly.controller.dto.RoleInsertReqDTO;
import org.oswh.sherly.controller.dto.RoleRespDTO;
import org.oswh.sherly.controller.dto.RoleUpdateReqDTO;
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
