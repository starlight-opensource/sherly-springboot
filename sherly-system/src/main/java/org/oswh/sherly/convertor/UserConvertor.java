package org.oswh.sherly.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.dto.BasicUserInfoRespDTO;
import org.oswh.sherly.controller.dto.UserInsertReqDTO;
import org.oswh.sherly.controller.dto.UserRespDTO;
import org.oswh.sherly.controller.dto.UserUpdateReqDTO;
import org.oswh.sherly.controller.eo.UserEO;
import org.oswh.sherly.model.UserDO;

/**
 * @author 孙泽文
 * @date 2023/8/25
 */
@Mapper
public interface UserConvertor {

    UserConvertor UserConvertor = Mappers.getMapper(UserConvertor.class);

    UserRespDTO convertToRespDTO (UserDO userDO);

    UserEO convertToEO (UserDO userDO);

    UserDO convertToDO (UserInsertReqDTO reqDTO);

    UserDO convertToDO (UserUpdateReqDTO reqDTO);

    BasicUserInfoRespDTO convertToInfoRespDTO(UserDO userDO);
}
