package org.oswh.sherly.convertor.user;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.oswh.sherly.controller.user.dto.UserSelfRespDTO;
import org.oswh.sherly.controller.user.dto.UserSelfUpdateReqDTO;
import org.oswh.sherly.controller.user.dto.UserUpdateReqDTO;
import org.oswh.sherly.model.UserDO;

/**
 * @author 孙泽文
 * @date 2023/8/25
 */
@Mapper
public interface UserSelfConvertor {

    UserSelfConvertor UserSelfConvertor = Mappers.getMapper(UserSelfConvertor.class);

    UserSelfRespDTO convertToRespDTO (UserDO userDO);

    UserDO convertToDO (UserSelfUpdateReqDTO reqDTO);

    UserDO convertToDO (UserUpdateReqDTO reqDTO);


}
