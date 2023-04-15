package com.guzi.sherly.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.guzi.sherly.admin.tenant.dao.TenantPackageDao;
import com.guzi.sherly.admin.tenant.dao.TenantPackageMenuDao;
import com.guzi.sherly.admin.tenant.dto.*;
import com.guzi.sherly.admin.tenant.model.TenantPackageDO;
import com.guzi.sherly.admin.tenant.model.TenantPackageMenuDO;
import com.guzi.sherly.common.enums.UsableEnum;
import com.guzi.sherly.common.model.PageResult;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static com.guzi.sherly.common.enums.UsableEnum.ENABLE;


/**
 * @author 谷子毅
 * @date 2022/11/15
 */
@Service
public class TenantPackageService {

    @Resource
    private TenantPackageDao tenantPackageDao;

    @Resource
    private TenantPackageMenuDao tenantPackageMenuDao;

    /**
     * 租户套餐列表
     * @param dto
     * @return
     */
    public PageResult<TenantPackagePageRespDTO> listPage(TenantPackagePageReqDTO dto) {
        IPage<TenantPackageDO> page = tenantPackageDao.listPage(dto);

        List<TenantPackagePageRespDTO> result = page.getRecords().stream().map(e -> {
            TenantPackagePageRespDTO tenantPackagePageRespDTO = new TenantPackagePageRespDTO();
            BeanUtils.copyProperties(e, tenantPackagePageRespDTO);
            return tenantPackagePageRespDTO;
        }).collect(Collectors.toList());

        return PageResult.build(result, page.getTotal());
    }

    /**
     * 租户套餐新增
     * @param dto
     */
    public void saveOne(TenantPackageInsertReqDTO dto) {
        TenantPackageDO tenantPackageDO = new TenantPackageDO();
        BeanUtils.copyProperties(dto, tenantPackageDO);
        tenantPackageDO.setUsable(ENABLE);
        tenantPackageDao.save(tenantPackageDO);
        List<TenantPackageMenuDO> tenantPackageMenuDOs = dto.getMenuIds().stream().map(e -> {
            TenantPackageMenuDO tenantPackageMenuDO = new TenantPackageMenuDO();
            tenantPackageMenuDO.setTenantPackageId(tenantPackageDO.getTenantPackageId());
            tenantPackageMenuDO.setMenuId(e);
            return tenantPackageMenuDO;
        }).collect(Collectors.toList());
        tenantPackageMenuDao.saveBatch(tenantPackageMenuDOs);
    }

    /**
     * 租户套餐删除
     * @param tenantPackageId
     */
    @Transactional(rollbackFor = Exception.class)
    public void removeOne(Long tenantPackageId) {
        tenantPackageMenuDao.removeMenuById(tenantPackageId);
        tenantPackageDao.removeById(tenantPackageId);
    }

    /**
     * 租户套餐更新
     * @param dto
     */
    public void updateOne(TenantPackageUpdateReqDTO dto) {
        TenantPackageDO tenantPackageDO = new TenantPackageDO();
        BeanUtils.copyProperties(dto, tenantPackageDO);
        tenantPackageDao.updateById(tenantPackageDO);
        tenantPackageMenuDao.removeMenuById(dto.getTenantPackageId());
        List<TenantPackageMenuDO> tenantPackageMenuDOs = dto.getMenuIds().stream().map(e -> {
            TenantPackageMenuDO tenantPackageMenuDO = new TenantPackageMenuDO();
            tenantPackageMenuDO.setTenantPackageId(dto.getTenantPackageId());
            tenantPackageMenuDO.setMenuId(e);
            return tenantPackageMenuDO;
        }).collect(Collectors.toList());
        tenantPackageMenuDao.saveBatch(tenantPackageMenuDOs);
    }

    /**
     * 租户套餐查询
     * @param dto
     * @return
     */
    public List<TenantPackageSelectRespDTO> listAll(TenantPackageSelectReqDTO dto) {
        List<TenantPackageDO> tenantPackageDOs = tenantPackageDao.listAll(dto);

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
        tenantPackageDao.usable(tenantPackageId, usable);
    }

    /**
     * 租户套餐详情
     * @param tenantPackageId
     * @return
     */
    public TenantPackageRespDTO getOne(Long tenantPackageId) {
        TenantPackageDO tenantPackageDO = tenantPackageDao.getById(tenantPackageId);
        TenantPackageRespDTO tenantPackageRespDTO = new TenantPackageRespDTO();
        BeanUtils.copyProperties(tenantPackageDO, tenantPackageRespDTO);
        List<TenantPackageMenuDO> tenantPackageMenuDOs = tenantPackageMenuDao.listByTenantPackageId(tenantPackageId);
        List<Long> menuIds = tenantPackageMenuDOs.stream().map(TenantPackageMenuDO::getMenuId).collect(Collectors.toList());
        tenantPackageRespDTO.setMenuIds(menuIds);
        return tenantPackageRespDTO;
    }
}
