package org.oswh.sherly.service;

import org.oswh.sherly.controller.dto.*;
import org.oswh.sherly.core.model.PageResult;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
public interface TenantService {

    PageResult<TenantPageRespDTO> listPage(TenantPageReqDTO dto);

    void saveOne(TenantInsertReqDTO dto);

    void updateOne(TenantUpdateReqDTO dto);

    void removeOne(String tenantId);

    void updateMenu(TenantMenuUpdateReqDTO dto);

    List<String> listMenu(String tenantId);

    void listExport(HttpServletResponse response);

}
