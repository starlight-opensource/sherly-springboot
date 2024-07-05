package org.oswh.sherly.db.mysql.permission;

import org.oswh.sherly.controller.admin.permission.vo.PermissionPageReqVO;
import org.oswh.sherly.mapper.SherlyMapper;
import org.oswh.sherly.model.PageResult;
import org.oswh.sherly.db.model.permission.PermissionDO;
import org.oswh.sherly.wrapper.SherlyLambdaQueryWrapper;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2024/4/27
 */
public interface PermissionMapper extends SherlyMapper<PermissionDO> {
    default PageResult<PermissionDO> selectPage(PermissionPageReqVO reqVO) {
        return selectPage(reqVO, PermissionDO.class, new SherlyLambdaQueryWrapper<PermissionDO>()
                .eqIfExist(PermissionDO::getPermissionCode, reqVO.getPermissionCode())
                .eqIfExist(PermissionDO::getPermissionName, reqVO.getPermissionName())
                .eqIfExist(PermissionDO::getPermissionType, reqVO.getPermissionType())
                .eqIfExist(PermissionDO::getComponentName, reqVO.getComponentName())
                .eqIfExist(PermissionDO::getComponentPath, reqVO.getComponentPath())
                .eqIfExist(PermissionDO::getPath, reqVO.getPath())
                .eqIfExist(PermissionDO::getUsable, reqVO.getUsable())
                .eqIfExist(PermissionDO::getSort, reqVO.getSort())
                .eqIfExist(PermissionDO::getParentId, reqVO.getParentId())
                .eqIfExist(PermissionDO::getVisible, reqVO.getVisible())
                .eqIfExist(PermissionDO::getAlwaysShow, reqVO.getAlwaysShow())
                .eqIfExist(PermissionDO::getKeepAlive, reqVO.getKeepAlive()));
    }

    default List<PermissionDO> selectTopPermissions() {
        return selectList(new SherlyLambdaQueryWrapper<PermissionDO>()
                .isNull(PermissionDO::getParentId));
    }
}
