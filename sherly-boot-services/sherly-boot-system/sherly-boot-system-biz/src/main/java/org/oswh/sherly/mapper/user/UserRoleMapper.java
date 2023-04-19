package org.oswh.sherly.mapper.user;

import org.oswh.sherly.common.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.model.UserRoleDO;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/22
 */
@Repository
public interface UserRoleMapper extends SherlyMapper<UserRoleDO> {

    /**
     * 根据角色id查询用户角色数量
     * @param roleId
     * @return
     */
    default Long countByRoleId(Long roleId) {
        return selectCount(UserRoleDO::getRoleId, roleId);
    }

    /**
     * 根据用户id删除用户角色数据
     * @param roleId
     */
    default void removeUserRoleByRoleId(Long roleId) {
        delete(UserRoleDO::getRoleId, roleId);
    }

    /**
     * 根据用户id查询用户角色数据
     * @param userId
     * @return
     */
    default List<UserRoleDO> listByUserId(Long userId) {
        return selectList(UserRoleDO::getUserId, userId);
    }

    /**
     * 用户角色数据保存
     * @param userId
     * @param roleIds
     */
    default void saveUserRole(Long userId, List<Long> roleIds) {
        List<UserRoleDO> list = new ArrayList<>();
        for (Long roleId : roleIds) {
            UserRoleDO userRoleDO = new UserRoleDO();
            userRoleDO.setUserId(userId);
            userRoleDO.setRoleId(roleId);
            list.add(userRoleDO);
        }
        insertBatch(list);
    }

    /**
     * 根据用户id删除用户角色数据
     * @param userId
     */
    default void removeUserRoleByUserId(Long userId) {
        delete(UserRoleDO::getUserId, userId);
    }

    /**
     * 根据用户ids查询用户角色数据
     * @param roleIds
     * @return
     */
    default List<UserRoleDO> listByRoleIds(List<Long> roleIds) {
        return selectList(UserRoleDO::getRoleId, roleIds);
    }
}
