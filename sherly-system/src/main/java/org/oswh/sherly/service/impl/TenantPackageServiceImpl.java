package org.oswh.sherly.service.impl;

import org.oswh.sherly.controller.dto.*;
import org.oswh.sherly.core.enums.UsableEnum;
import org.oswh.sherly.core.model.PageResult;
import org.oswh.sherly.mapper.TenantPackageMapper;
import org.oswh.sherly.mapper.TenantPackageMenuMapper;
import org.oswh.sherly.model.TenantPackageDO;
import org.oswh.sherly.model.TenantPackageMenuDO;
import org.oswh.sherly.service.TenantPackageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static org.oswh.sherly.convertor.TenantPackageConvertor.TenantPackageConvertor;
import static org.oswh.sherly.core.enums.UsableEnum.ENABLE;

/**
 * @author 谷子毅
 * @date 2024/3/7
 */
@Service
public class TenantPackageServiceImpl implements TenantPackageService {

    @Resource
    private TenantPackageMapper tenantPackageMapper;

    @Resource
    private TenantPackageMenuMapper tenantPackageMenuMapper;

    /**
     * 租户套餐列表
     * @param dto
     * @return
     */
    @Override
    public PageResult<TenantPackagePageRespDTO> listPage(TenantPackagePageReqDTO dto) {
        return tenantPackageMapper.listPage(dto);
    }

    /**
     * 租户套餐新增
     * @param dto
     */
    @Override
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
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeOne(String tenantPackageId) {
        tenantPackageMenuMapper.removeMenuById(tenantPackageId);
        tenantPackageMapper.deleteById(tenantPackageId);
    }

    /**
     * 租户套餐更新
     * @param dto
     */
    @Override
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
    @Override
    public List<TenantPackageSelectRespDTO> listAll(TenantPackageSelectReqDTO dto) {
        List<TenantPackageDO> tenantPackageDOs = tenantPackageMapper.listAll(dto);
        return TenantPackageConvertor.convertToSelectRespDTO(tenantPackageDOs);
    }

    /**
     * 租户套餐可用性
     * @param tenantPackageId
     * @param usable
     */
    @Override
    public void usable(String tenantPackageId, UsableEnum usable) {
        tenantPackageMapper.usable(tenantPackageId, usable);
    }

    /**
     * 租户套餐详情
     * @param tenantPackageId
     * @return
     */
    @Override
    public TenantPackageRespDTO getOne(String tenantPackageId) {
        TenantPackageDO tenantPackageDO = tenantPackageMapper.selectById(tenantPackageId);
        TenantPackageRespDTO tenantPackageRespDTO =TenantPackageConvertor.convertToRespDTO(tenantPackageDO);
        List<TenantPackageMenuDO> tenantPackageMenuDOs = tenantPackageMenuMapper.listByTenantPackageId(tenantPackageId);
        List<String> menuIds = tenantPackageMenuDOs.stream().map(TenantPackageMenuDO::getMenuId).collect(Collectors.toList());
        tenantPackageRespDTO.setMenuIds(menuIds);
        return tenantPackageRespDTO;
    }

}
