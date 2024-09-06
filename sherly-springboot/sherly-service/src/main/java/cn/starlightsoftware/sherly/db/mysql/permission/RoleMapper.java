package cn.starlightsoftware.sherly.db.mysql.permission;

import cn.starlightsoftware.sherly.controller.admin.permission.vo.RolePageReqVO;
import cn.starlightsoftware.sherly.mapper.SherlyMapper;
import cn.starlightsoftware.sherly.model.PageResult;
import cn.starlightsoftware.sherly.db.model.permission.RoleDO;

/**
 * @author 谷子毅
 * @date 2024/4/27
 */
public interface RoleMapper extends SherlyMapper<RoleDO> {

    PageResult<RoleDO> selectPage(RolePageReqVO reqVO);
}
