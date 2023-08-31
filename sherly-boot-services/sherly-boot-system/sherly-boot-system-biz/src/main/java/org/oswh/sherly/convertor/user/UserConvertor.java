package org.oswh.sherly.convertor.user;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.generic.dto.BasicUserInfoRespDTO;
import org.oswh.sherly.controller.user.dto.UserInsertReqDTO;
import org.oswh.sherly.controller.user.dto.UserRespDTO;
import org.oswh.sherly.controller.user.dto.UserUpdateReqDTO;
import org.oswh.sherly.controller.user.eo.UserEO;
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
