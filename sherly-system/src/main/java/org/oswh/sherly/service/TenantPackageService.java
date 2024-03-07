package org.oswh.sherly.service;

import org.oswh.sherly.controller.dto.*;
import org.oswh.sherly.core.enums.UsableEnum;
import org.oswh.sherly.core.model.PageResult;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/11/15
 */
public interface TenantPackageService {

    PageResult<TenantPackagePageRespDTO> listPage(TenantPackagePageReqDTO dto);

    void saveOne(TenantPackageInsertReqDTO dto);

    void removeOne(String tenantPackageId);

    void updateOne(TenantPackageUpdateReqDTO dto);

    List<TenantPackageSelectRespDTO> listAll(TenantPackageSelectReqDTO dto);

    void usable(String tenantPackageId, UsableEnum usable);

    TenantPackageRespDTO getOne(String tenantPackageId);

}
