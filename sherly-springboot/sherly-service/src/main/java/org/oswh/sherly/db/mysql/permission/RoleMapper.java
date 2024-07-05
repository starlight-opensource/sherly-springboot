package org.oswh.sherly.db.mysql.permission;

import org.oswh.sherly.controller.admin.permission.vo.RolePageReqVO;
import org.oswh.sherly.mapper.SherlyMapper;
import org.oswh.sherly.model.PageResult;
import org.oswh.sherly.db.model.permission.RoleDO;

/**
 * @author 谷子毅
 * @date 2024/4/27
 */
public interface RoleMapper extends SherlyMapper<RoleDO> {

    PageResult<RoleDO> selectPage(RolePageReqVO reqVO);
}
