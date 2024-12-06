package cn.starlightsoftware.sherly.db.mapper.permission;

import cn.starlightsoftware.sherly.controller.admin.permission.vo.RolePageReqVO;
import cn.starlightsoftware.sherly.db.model.permission.RoleDO;
import cn.starlightsoftware.sherly.framework.mybatisplus.mapper.SherlyMapper;
import cn.starlightsoftware.sherly.model.PageResult;

/**
 * @author 谷子毅
 */
public interface RoleMapper extends SherlyMapper<RoleDO> {

    PageResult<RoleDO> selectPage(RolePageReqVO reqVO);
}
