package cn.starlightsoftware.sherly.convertor;

import cn.starlightsoftware.sherly.controller.admin.permission.vo.RolePermissionRespDTO;
import cn.starlightsoftware.sherly.db.model.permission.RolePermissionDO;
import cn.starlightsoftware.sherly.framework.utils.StreamUtil;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author 谷子毅
 */
@Mapper
public interface RoleConvertor {

    RoleConvertor RoleConvertor = Mappers.getMapper(RoleConvertor.class);

    static RolePermissionRespDTO buildRolePermissionRespVO(List<RolePermissionDO> rolePermissionList) {
        return new RolePermissionRespDTO().setPermissionIds(StreamUtil.toList(rolePermissionList, RolePermissionDO::getPermissionId));
    }
}
