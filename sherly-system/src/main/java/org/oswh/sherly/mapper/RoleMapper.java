package org.oswh.sherly.mapper;

import org.oswh.sherly.controller.dto.RolePageReqDTO;
import org.oswh.sherly.controller.dto.RolePageRespDTO;
import org.oswh.sherly.controller.dto.RoleSelectReqDTO;
import org.oswh.sherly.controller.dto.RoleSelectRespDTO;
import org.oswh.sherly.core.model.PageResult;
import org.oswh.sherly.core.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.core.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.model.RoleDO;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/22
 */
@Repository
public interface RoleMapper extends SherlyMapper<RoleDO> {

    /**
     * 角色查询
     * @param dto
     * @return
     */
    default List<RoleSelectRespDTO> selectList(RoleSelectReqDTO dto) {
        return selectList(RoleSelectRespDTO.class, new SherlyLambdaQueryWrapper<RoleDO>());
    }

    /**
     * 根据角色名称查询角色数据
     * @param roleName
     * @return
     */
    default RoleDO getByRoleName(String roleName) {
        return selectOne(RoleDO::getRoleName, roleName);
    }

    /**
     * 角色分页
     * @param dto
     * @return
     */
    default PageResult<RolePageRespDTO> listPage(RolePageReqDTO dto) {
        return selectPage(dto, RolePageRespDTO.class, new SherlyLambdaQueryWrapper<RoleDO>()
                .likeIfExist(RoleDO::getRoleName, dto.getRoleName()));
    }
}
