package org.oswh.sherly.service;


import org.oswh.sherly.controller.dto.*;
import org.oswh.sherly.core.model.PageResult;

/**
 * @author 谷子毅
 * @date 2022/7/13
 */
public interface UserSelfService {

    UserSelfRespDTO getSelf();

    void updatePassword(UserUpdatePasswordReqDTO dto);

    void updateSelf(UserSelfUpdateReqDTO dto);

    void updateAvatar(String avatarPath);

    PageResult<OperationLogPageRespDTO> operationLogListPage(OperationLogSelfPageReqDTO dto);

}
