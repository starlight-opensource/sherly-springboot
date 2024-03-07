package org.oswh.sherly.service;

import org.oswh.sherly.controller.dto.*;
import org.oswh.sherly.core.model.PageResult;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
public interface RoleService {

    PageResult<RolePageRespDTO> listPage(RolePageReqDTO dto);

    RoleRespDTO getOne(String roleId);

    void saveOne(RoleInsertReqDTO dto);

    void updateOne(RoleUpdateReqDTO dto);

    void removeOne(String roleId);

    List<RoleSelectRespDTO> listAll(RoleSelectReqDTO dto);

}
