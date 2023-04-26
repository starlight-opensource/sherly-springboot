package org.oswh.sherly.mapper.tenant;

import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.tenant.dto.TenantPageReqDTO;
import org.oswh.sherly.controller.tenant.dto.TenantPageRespDTO;
import org.oswh.sherly.model.TenantDO;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/22
 */
@Repository
public interface TenantMapper extends SherlyMapper<TenantDO> {
    /**
     * 根据租户code查询租户信息
     * @param tenantCode
     * @return
     */
    default TenantDO getByTenantCode(String tenantCode) {
        return selectOne(TenantDO::getTenantCode, tenantCode);
    }

    /**
     * 根据租户codes查询未到期的租户数据
     * @param tenantCodes
     * @return
     */
    default List<TenantDO> listAvailableByTenantCodes(List<String> tenantCodes) {
        return selectList(new SherlyLambdaQueryWrapper<TenantDO>()
                .inIfExist(TenantDO::getTenantCode, tenantCodes)
                .geIfExist(TenantDO::getExpireTime, new Date()));
    }

    /**
     * 租户查重
     * @param tenantName
     * @param tenantCode
     * @return
     */
    default TenantDO getByTenantNameOrTenantCode(String tenantName, String tenantCode) {
        return selectOne(new SherlyLambdaQueryWrapper<TenantDO>()
                .eq(TenantDO::getTenantName, tenantName)
                .or()
                .eq(TenantDO::getTenantCode, tenantCode));
    }

    /**
     * 租户条件分页
     * @param dto
     * @return
     */
    default PageResult<TenantPageRespDTO> listPage(TenantPageReqDTO dto) {
        return selectPage(dto, TenantPageRespDTO.class, new SherlyLambdaQueryWrapper<TenantDO>()
                .likeIfExist(TenantDO::getTenantName, dto.getTenantName())
                .likeIfExist(TenantDO::getTenantCode, dto.getTenantCode())
                .likeIfExist(TenantDO::getContactUser, dto.getContactUser())
                .likeIfExist(TenantDO::getContactPhone, dto.getContactPhone())
                .betweenIfExist(TenantDO::getExpireTime, dto.getBeginExpireTime(), dto.getEndExpireTime())
                .betweenIfExist(TenantDO::getUserLimit, dto.getBeginUserLimit(), dto.getEndUserLimit())
                .betweenIfExist(TenantDO::getCreateTime, dto.getBeginTime(), dto.getEndTime())
                .orderByDesc(TenantDO::getTenantId));
    }
}
