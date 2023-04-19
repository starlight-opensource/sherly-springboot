package org.oswh.sherly.mapper.user;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.user.dto.UserPageReqDTO;
import org.oswh.sherly.controller.user.dto.UserSelectReqDTO;
import org.oswh.sherly.controller.user.dto.UserSelectRespDTO;
import org.oswh.sherly.model.UserDO;
import org.oswh.sherly.model.UserRoleDO;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/18
 */

@Repository
public interface UserMapper extends SherlyMapper<UserDO> {
    /**
     * 用户部门更新
     * @param departmentId
     */
    default void updateDepartmentId(Long departmentId) {
        update(new LambdaUpdateWrapper<UserDO>()
                .set(UserDO::getDepartmentId, 1L)
                .eq(UserDO::getDepartmentId, departmentId));
    }

    /**
     * 根据手机号查询用户数据
     * @param phone
     * @return
     */
    default UserDO getByPhone(String phone) {
        return selectOne(UserDO::getPhone, phone);
    }

    /**
     * 用户禁用/启用
     * @param userId
     * @param usable
     */
    default void usable(Long userId, UsableEnum usable) {
        update(new LambdaUpdateWrapper<UserDO>()
                .set(UserDO::getUsable, usable)
                .eq(UserDO::getUserId, userId));
    }

    /**
     * 用户条件查询
     * @param dto
     * @return
     */
    default List<UserSelectRespDTO> listAll(UserSelectReqDTO dto) {
        return selectList(UserSelectRespDTO.class, new SherlyLambdaQueryWrapper<UserDO>()
                .select(UserDO.class, dto.getQuery())
                .likeIfExist(UserDO::getNickname, dto.getNickname())
                .likeIfExist(UserDO::getPhone, dto.getPhone())
                .likeIfExist(UserDO::getEmail, dto.getEmail())
                .inIfExist(UserDO::getDepartmentId, dto.getDepartmentIds())
                .likeIfExist(UserDO::getRealName, dto.getRealName())
                .eqIfExist(UserDO::getUsable, dto.getUsable())
                .inIfExist(UserDO::getUserId, dto.getUserIds()));
    }

    /**
     * 用户分页
     * @param dto
     * @return
     */
    default IPage<UserDO> listPage(UserPageReqDTO dto) {
        return selectPage(dto, new SherlyLambdaQueryWrapper<UserDO>()
                .likeIfExist(UserDO::getPhone, dto.getPhone())
                .likeIfExist(UserDO::getRealName, dto.getRealName())
                .likeIfExist(UserDO::getNickname, dto.getNickname())
                .likeIfExist(UserDO::getEmail, dto.getEmail())
                .inIfExist(UserDO::getDepartmentId, dto.getDepartmentIds())
                .eqIfExist(UserDO::getUsable, dto.getUsable())
                .betweenIfExist(UserDO::getCreateTime, dto.getBeginTime(), dto.getEndTime())
                .orderByDesc(UserDO::getUserId));
    }

    default void updateLoginMsg(Long userId, String ip) {
        update(new LambdaUpdateWrapper<UserDO>()
                .set(UserDO::getLastLoginIp, ip)
                .set(UserDO::getLastLoginTime, new Date())
                .eq(UserDO::getUserId, userId));
    }

    List<UserRoleDO> listByRoleIds(List<Long> roleIds);
}
