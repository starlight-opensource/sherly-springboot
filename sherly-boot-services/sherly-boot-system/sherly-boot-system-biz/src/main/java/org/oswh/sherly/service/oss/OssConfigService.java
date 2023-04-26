package org.oswh.sherly.service.oss;

import cn.hutool.json.JSONUtil;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.oss.client.OssClientConfig;
import org.oswh.sherly.common.modules.oss.client.OssClientFactory;
import org.oswh.sherly.common.modules.security.util.SecurityUtil;
import org.oswh.sherly.controller.oss.dto.*;
import org.oswh.sherly.mapper.oss.OssConfigMapper;
import org.oswh.sherly.model.OssConfigDO;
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
    private OssConfigMapper ossConfigMapper;

    @Resource
    private OssClientFactory ossClientFactory;

    /**
     * 对象存储配置分页
     * @param dto
     * @return
     */
    public PageResult<OssConfigPageRespDTO> listPage(OssConfigPageReqDTO dto) {
        return ossConfigMapper.selectPage(dto);
    }

    /**
     * 对象存储配置详情
     * @param configId
     * @return
     */
    public OssConfigRespDTO getOne(Long configId) {
        OssConfigDO ossConfigDO = ossConfigMapper.selectById(configId);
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
        ossConfigMapper.insert(ossConfigDO);
    }

    /**
     * 对象存储配置更新
     * @param dto
     */
    public void updateOne(OssConfigUpdateReqDTO dto) {
        OssConfigDO ossConfigDO = new OssConfigDO();
        BeanUtils.copyProperties(dto, ossConfigDO);
        ossConfigDO.setConfig(parseConfig(dto.getConfig()));
        ossConfigMapper.updateById(ossConfigDO);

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
        OssConfigDO config = ossConfigMapper.selectById(configId);
        ossConfigMapper.deleteById(configId);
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
        List<OssConfigDO> list = ossConfigMapper.selectList();
        list = list.stream().peek(e -> {
            e.setUsable(DISABLE);
            if (Objects.equals(configId, e.getConfigId())) {
                e.setUsable(ENABLE);
            }
        }).collect(Collectors.toList());

        ossConfigMapper.insertBatch(list);

        // 从clients容器中删除该租户的client
        ossClientFactory.removeOssClient(SecurityUtil.getTenantCode());
    }
}
