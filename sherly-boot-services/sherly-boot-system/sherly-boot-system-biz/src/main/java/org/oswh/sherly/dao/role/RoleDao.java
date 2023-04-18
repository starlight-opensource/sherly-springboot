package org.oswh.sherly.dao.role;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.role.dto.RolePageReqDTO;
import org.oswh.sherly.controller.role.dto.RoleSelectReqDTO;
import org.oswh.sherly.mapper.role.RoleMapper;
import org.oswh.sherly.model.RoleDO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/25
 */
@Service
public class RoleDao extends SherlyServiceImpl<RoleMapper, RoleDO> {

    /**
     * 角色分页
     * @param dto
     * @return
     */
    public IPage<RoleDO> listPage(RolePageReqDTO dto) {
        SherlyLambdaQueryWrapper<RoleDO> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper
                .likeIfExist(RoleDO::getRoleName, dto.getRoleName());
        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
    }

    /**
     * 根据角色名称查询角色数据
     * @param roleName
     * @return
     */
    public RoleDO getByRoleName(String roleName) {
        LambdaQueryWrapper<RoleDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RoleDO::getRoleName, roleName);
        return this.getOne(wrapper, false);
    }

    /**
     * 角色查询
     * @param dto
     * @return
     */
    public List<RoleDO> listAll(RoleSelectReqDTO dto) {
        LambdaQueryWrapper<RoleDO> wrapper = new LambdaQueryWrapper<>();
        return this.list(wrapper);
    }
}
