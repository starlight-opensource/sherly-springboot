package cn.starlightsoftware.sherly.convertor;

import cn.starlightsoftware.sherly.controller.admin.user.vo.UserRoleRespDTO;
import cn.starlightsoftware.sherly.db.model.permission.UserRoleDO;
import cn.starlightsoftware.sherly.framework.utils.StreamUtil;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author 谷子毅
 */
@Mapper
public interface UserConvertor {

    UserConvertor UserConvertor = Mappers.getMapper(UserConvertor.class);

    static UserRoleRespDTO buildUserRoleRespVO(List<UserRoleDO> userRoleList) {
        return new UserRoleRespDTO().setRoleIds(StreamUtil.toList(userRoleList, UserRoleDO::getRoleId));
    }
}
