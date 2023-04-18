package org.oswh.sherly.dao.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.user.dto.UserPageReqDTO;
import org.oswh.sherly.controller.user.dto.UserSelectReqDTO;
import org.oswh.sherly.mapper.user.UserMapper;
import org.oswh.sherly.model.UserDO;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/25
 */
@Service
public class UserDao extends SherlyServiceImpl<UserMapper, UserDO> {

    /**
     * 用户分页
     * @param dto
     * @return
     */
    public IPage<UserDO> listPage(UserPageReqDTO dto) {
        SherlyLambdaQueryWrapper<UserDO> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper.likeIfExist(UserDO::getPhone, dto.getPhone())
                .likeIfExist(UserDO::getRealName, dto.getRealName())
                .likeIfExist(UserDO::getNickname, dto.getNickname())
                .likeIfExist(UserDO::getEmail, dto.getEmail())
                .inIfExist(UserDO::getDepartmentId, dto.getDepartmentIds())
                .eqIfExist(UserDO::getUsable, dto.getUsable())
                .betweenIfExist(UserDO::getCreateTime, dto.getBeginTime(), dto.getEndTime())
                .orderByDesc(UserDO::getUserId);
        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
    }

    /**
     * 用户部门更新
     * @param departmentId
     */
    public void updateDepartmentId(Long departmentId) {
        LambdaUpdateWrapper<UserDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(UserDO::getDepartmentId, 1L)
                .eq(UserDO::getDepartmentId, departmentId);
        this.update(wrapper);
    }

    /**
     * 用户禁用/启用
     * @param userId
     * @param usable
     */
    public void usable(Long userId, UsableEnum usable) {
        LambdaUpdateWrapper<UserDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(UserDO::getUsable, usable)
                .eq(UserDO::getUserId, userId);
        this.update(wrapper);
    }

    /**
     * 根据手机号查询用户数据
     * @param phone
     * @return
     */
    public UserDO getByPhone(String phone) {
        LambdaQueryWrapper<UserDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserDO::getPhone, phone);
        return this.getOne(wrapper, false);
    }

    /**
     * 用户条件查询
     * @param dto
     * @return
     */
    public List<UserDO> listAll(UserSelectReqDTO dto) {
        SherlyLambdaQueryWrapper<UserDO> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper
                .select(UserDO.class, dto.getQuery())
                .likeIfExist(UserDO::getNickname, dto.getNickname())
                .likeIfExist(UserDO::getPhone, dto.getPhone())
                .likeIfExist(UserDO::getEmail, dto.getEmail())
                .inIfExist(UserDO::getDepartmentId, dto.getDepartmentIds())
                .likeIfExist(UserDO::getRealName, dto.getRealName())
                .eqIfExist(UserDO::getUsable, dto.getUsable())
                .inIfExist(UserDO::getUserId, dto.getUserIds());
        return this.list(wrapper);
    }

    public void updateLoginMsg(Long userId, String ip) {
        LambdaUpdateWrapper<UserDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(UserDO::getLastLoginIp, ip)
                .set(UserDO::getLastLoginTime, new Date())
                .eq(UserDO::getUserId, userId);
        this.update(wrapper);

    }
}
