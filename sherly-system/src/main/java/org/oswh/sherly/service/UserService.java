package org.oswh.sherly.service;

import org.oswh.sherly.controller.dto.*;
import org.oswh.sherly.core.enums.UsableEnum;
import org.oswh.sherly.core.model.PageResult;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
public interface UserService {

    PageResult<UserPageRespDTO> listPage(UserPageReqDTO dto);

    void listExport(HttpServletResponse response);

    UserRespDTO getOne(String userId);

    void saveOne(UserInsertReqDTO dto);

    void updateOne(UserUpdateReqDTO dto);

    void removeOne(String userId);

    void usable(String userId, UsableEnum usable);

    List<UserSelectRespDTO> listAll(UserSelectReqDTO dto);
}
