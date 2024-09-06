package cn.starlightsoftware.sherly.db.mysql.user;

import cn.starlightsoftware.sherly.controller.admin.user.vo.UserPageReqVO;
import cn.starlightsoftware.sherly.mapper.SherlyMapper;
import cn.starlightsoftware.sherly.model.PageResult;
import cn.starlightsoftware.sherly.db.model.user.UserDO;
import cn.starlightsoftware.sherly.wrapper.SherlyLambdaQueryWrapper;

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
                .eqIfExist(UserDO::getUsable, reqVO.getUsable())
                .betweenIfExist(UserDO::getCreateTime, reqVO.getCreateTime())
        );
    }

}
