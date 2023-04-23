package org.oswh.sherly.service.tenant;

import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.controller.tenant.dto.*;
import org.oswh.sherly.mapper.tenant.TenantPackageMapper;
import org.oswh.sherly.mapper.tenant.TenantPackageMenuMapper;
import org.oswh.sherly.model.TenantPackageDO;
import org.oswh.sherly.model.TenantPackageMenuDO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.enums.UsableEnum.ENABLE;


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
        TenantPackageDO tenantPackageDO = new TenantPackageDO();
        BeanUtils.copyProperties(dto, tenantPackageDO);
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
        TenantPackageDO tenantPackageDO = new TenantPackageDO();
        BeanUtils.copyProperties(dto, tenantPackageDO);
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

        return tenantPackageDOs.stream().map(e -> {
            TenantPackageSelectRespDTO tenantPackageSelectRespDTO = new TenantPackageSelectRespDTO();
            BeanUtils.copyProperties(e, tenantPackageSelectRespDTO);
            return tenantPackageSelectRespDTO;
        }).collect(Collectors.toList());
    }

    /**
     * 租户套餐可用性
     * @param tenantPackageId
     * @param usable
     */
    public void usable(Long tenantPackageId, UsableEnum usable) {
        tenantPackageMapper.usable(tenantPackageId, usable);
    }

    /**
     * 租户套餐详情
     * @param tenantPackageId
     * @return
     */
    public TenantPackageRespDTO getOne(Long tenantPackageId) {
        TenantPackageDO tenantPackageDO = tenantPackageMapper.selectById(tenantPackageId);
        TenantPackageRespDTO tenantPackageRespDTO = new TenantPackageRespDTO();
        BeanUtils.copyProperties(tenantPackageDO, tenantPackageRespDTO);
        List<TenantPackageMenuDO> tenantPackageMenuDOs = tenantPackageMenuMapper.listByTenantPackageId(tenantPackageId);
        List<String> menuIds = tenantPackageMenuDOs.stream().map(TenantPackageMenuDO::getMenuId).collect(Collectors.toList());
        tenantPackageRespDTO.setMenuIds(menuIds);
        return tenantPackageRespDTO;
    }
}
