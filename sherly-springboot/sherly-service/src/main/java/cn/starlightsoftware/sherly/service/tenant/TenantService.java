package cn.starlightsoftware.sherly.service.tenant;

import cn.starlightsoftware.sherly.controller.admin.tenant.vo.TenantSaveReqVO;

import javax.validation.Valid;

/**
 * @author 谷子毅
 * @date 2024/6/28
 */
public interface TenantService {

    /**
     * 租户新增
     * @param reqVO
     */
    void save(@Valid TenantSaveReqVO reqVO);



}
