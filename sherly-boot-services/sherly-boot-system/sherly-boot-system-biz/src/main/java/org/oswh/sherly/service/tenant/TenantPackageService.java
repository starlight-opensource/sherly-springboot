package org.oswh.sherly.service.tenant;

import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.controller.tenant.dto.*;
import org.oswh.sherly.mapper.tenant.TenantPackageMapper;
import org.oswh.sherly.mapper.tenant.TenantPackageMenuMapper;
import org.oswh.sherly.model.TenantPackageDO;
import org.oswh.sherly.model.TenantPackageMenuDO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.enums.UsableEnum.ENABLE;
import static org.oswh.sherly.convertor.tenant.TenantPackageConvertor.TenantPackageConvertor;


/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Service
public class TenantPackageService {

    @Resource
    private TenantPackageMapper tenantPackageMapper;

    @Resource
    private TenantPackageMenuMapper tenantPackageMenuMapper;

    /**
     * 租户套餐列表
     * @param dto
     * @return
     */
    public PageResult<TenantPackagePageRespDTO> listPage(TenantPackagePageReqDTO dto) {
        return tenantPackageMapper.listPage(dto);
    }

    /**
     * 租户套餐新增
     * @param dto
     */
    public void saveOne(TenantPackageInsertReqDTO dto) {
        TenantPackageDO tenantPackageDO = TenantPackageConvertor.convertToDO(dto);
        tenantPackageDO.setUsable(ENABLE);
        tenantPackageMapper.insert(tenantPackageDO);
        List<TenantPackageMenuDO> tenantPackageMenuDOs = dto.getMenuIds().stream().map(e -> {
            TenantPackageMenuDO tenantPackageMenuDO = new TenantPackageMenuDO();
            tenantPackageMenuDO.setTenantPackageId(tenantPackageDO.getTenantPackageId());
            tenantPackageMenuDO.setMenuId(e);
            return tenantPackageMenuDO;
        }).collect(Collectors.toList());
        tenantPackageMenuMapper.insertBatch(tenantPackageMenuDOs);
    }

    /**
     * 租户套餐删除
     * @param tenantPackageId
     */
    @Transactional(rollbackFor = Exception.class)
    public void removeOne(String tenantPackageId) {
        tenantPackageMenuMapper.removeMenuById(tenantPackageId);
        tenantPackageMapper.deleteById(tenantPackageId);
    }

    /**
     * 租户套餐更新
     * @param dto
     */
    public void updateOne(TenantPackageUpdateReqDTO dto) {
        TenantPackageDO tenantPackageDO = TenantPackageConvertor.convertToDO(dto);
        tenantPackageMapper.updateById(tenantPackageDO);
        tenantPackageMenuMapper.removeMenuById(dto.getTenantPackageId());
        List<TenantPackageMenuDO> tenantPackageMenuDOs = dto.getMenuIds().stream().map(e -> {
            TenantPackageMenuDO tenantPackageMenuDO = new TenantPackageMenuDO();
            tenantPackageMenuDO.setTenantPackageId(dto.getTenantPackageId());
            tenantPackageMenuDO.setMenuId(e);
            return tenantPackageMenuDO;
        }).collect(Collectors.toList());
        tenantPackageMenuMapper.insertBatch(tenantPackageMenuDOs);
    }

    /**
     * 租户套餐查询
     * @param dto
     * @return
     */
    public List<TenantPackageSelectRespDTO> listAll(TenantPackageSelectReqDTO dto) {
        List<TenantPackageDO> tenantPackageDOs = tenantPackageMapper.listAll(dto);
        return TenantPackageConvertor.convertToSelectRespDTO(tenantPackageDOs);
    }

    /**
     * 租户套餐可用性
     * @param tenantPackageId
     * @param usable
     */
    public void usable(String tenantPackageId, UsableEnum usable) {
        tenantPackageMapper.usable(tenantPackageId, usable);
    }

    /**
     * 租户套餐详情
     * @param dto
     * @return
     */
    public TenantPackageRespDTO getOne(TenantDetailReqDTO dto) {
        String tenantPackageId = dto.getTenantPackageId();
        TenantPackageDO tenantPackageDO = tenantPackageMapper.selectById(tenantPackageId);
        TenantPackageRespDTO tenantPackageRespDTO =TenantPackageConvertor.convertToRespDTO(tenantPackageDO);
        List<TenantPackageMenuDO> tenantPackageMenuDOs = tenantPackageMenuMapper.listByTenantPackageId(tenantPackageId);
        List<String> menuIds = tenantPackageMenuDOs.stream().map(TenantPackageMenuDO::getMenuId).collect(Collectors.toList());
        tenantPackageRespDTO.setMenuIds(menuIds);
        return tenantPackageRespDTO;
    }
}
