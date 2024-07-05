package org.oswh.sherly.db.mysql.user;

import org.oswh.sherly.controller.admin.user.vo.UserPageReqVO;
import org.oswh.sherly.mapper.SherlyMapper;
import org.oswh.sherly.model.PageResult;
import org.oswh.sherly.db.model.user.UserDO;
import org.oswh.sherly.wrapper.SherlyLambdaQueryWrapper;

/**
 * @author 谷子毅
 * @date 2024/4/25
 */
public interface UserMapper extends SherlyMapper<UserDO> {

    default PageResult<UserDO> selectPage(UserPageReqVO reqVO) {
        return selectPage(reqVO, UserDO.class, new SherlyLambdaQueryWrapper<UserDO>()
                .eqIfExist(UserDO::getUsername, reqVO.getUsername())
                .eqIfExist(UserDO::getNickname, reqVO.getNickname())
                .eqIfExist(UserDO::getPhone, reqVO.getPhone())
                .eqIfExist(UserDO::getEmail, reqVO.getEmail())
                .eqIfExist(UserDO::getDepartmentId, reqVO.getDepartmentId())
                .eqIfExist(UserDO::getUsable, reqVO.getUsable())
                .betweenIfExist(UserDO::getCreateTime, reqVO.getCreateTime())
        );
    }

}
