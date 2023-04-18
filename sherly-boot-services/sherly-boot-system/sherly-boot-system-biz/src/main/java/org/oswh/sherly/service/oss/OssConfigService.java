package org.oswh.sherly.service.oss;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.security.util.SecurityUtil;
import org.oswh.sherly.controller.oss.dto.*;
import org.oswh.sherly.dao.oss.OssConfigDao;
import org.oswh.sherly.model.OssClientConfig;
import org.oswh.sherly.model.OssConfigDO;
import org.oswh.sherly.other.oss.client.OssClientFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.enums.UsableEnum.DISABLE;
import static org.oswh.sherly.common.enums.UsableEnum.ENABLE;

/**
 * @author 谷子毅
 * @date 2022/6/24
 */
@Service
public class OssConfigService {

    @Resource
    private OssConfigDao ossConfigDao;

    @Resource
    private OssClientFactory ossClientFactory;

    /**
     * 对象存储配置分页
     * @param dto
     * @return
     */
    public PageResult<OssConfigPageRespDTO> listPage(OssConfigPageReqDTO dto) {
        IPage<OssConfigDO> page = ossConfigDao.page(new Page<>(dto.getCurrent(), dto.getSize()));

        List<OssConfigPageRespDTO> result = page.getRecords().stream().map(e -> {
            OssConfigPageRespDTO vo = new OssConfigPageRespDTO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).collect(Collectors.toList());

        return PageResult.build(result, page.getTotal());
    }

    /**
     * 对象存储配置详情
     * @param configId
     * @return
     */
    public OssConfigRespDTO getOne(Long configId) {
        OssConfigDO ossConfigDO = ossConfigDao.getById(configId);
        OssClientConfig config = ossConfigDO.getConfig();
        String configStr = JSONUtil.toJsonStr(config);
        Map<String, Object> map = JSONUtil.toBean(configStr, Map.class);

        OssConfigRespDTO vo = new OssConfigRespDTO();
        BeanUtils.copyProperties(ossConfigDO, vo);
        vo.setConfig(map);

        return vo;
    }

    /**
     * 对象存储配置新增
     * @param dto
     */
    public void saveOne(OssConfigInsertReqDTO dto) {
        OssConfigDO ossConfigDO = new OssConfigDO();
        BeanUtils.copyProperties(dto, ossConfigDO);
        ossConfigDO.setUsable(DISABLE);
        ossConfigDO.setConfig(parseConfig(dto.getConfig()));
        ossConfigDao.save(ossConfigDO);
    }

    /**
     * 对象存储配置更新
     * @param dto
     */
    public void updateOne(OssConfigUpdateReqDTO dto) {
        OssConfigDO ossConfigDO = new OssConfigDO();
        BeanUtils.copyProperties(dto, ossConfigDO);
        ossConfigDO.setConfig(parseConfig(dto.getConfig()));
        ossConfigDao.updateById(ossConfigDO);

        // 如果是激活状态那么需要从clients容器中删除该租户的client
        if (ossConfigDO.getUsable() == ENABLE) {
            ossClientFactory.removeOssClient(SecurityUtil.getTenantCode());
        }
    }

    /**
     * 解析map转换成object
     * @param config
     * @return
     */
    private OssClientConfig parseConfig(Map<String, Object> config) {
        String configStr = JSONUtil.toJsonStr(config);
        return JSONUtil.toBean(configStr, OssClientConfig.class);
    }

    /**
     * 对象存储配置删除
     * @param configId
     */
    public void removeOne(Long configId) {
        OssConfigDO config = ossConfigDao.getById(configId);
        ossConfigDao.removeById(configId);
        if (Objects.equals(config.getUsable(), ENABLE)) {
            // 从clients容器中删除该租户的client
            ossClientFactory.removeOssClient(SecurityUtil.getTenantCode());
        }
    }

    /**
     * 对象存储配置激活
     * @param configId
     */
    public void enableOne(Long configId) {
        List<OssConfigDO> list = ossConfigDao.list();
        list = list.stream().peek(e -> {
            e.setUsable(DISABLE);
            if (Objects.equals(configId, e.getConfigId())) {
                e.setUsable(ENABLE);
            }
        }).collect(Collectors.toList());

        ossConfigDao.updateBatchById(list);

        // 从clients容器中删除该租户的client
        ossClientFactory.removeOssClient(SecurityUtil.getTenantCode());
    }
}
