package org.oswh.sherly.mapper.oss;

import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.controller.oss.dto.OssConfigPageReqDTO;
import org.oswh.sherly.controller.oss.dto.OssConfigPageRespDTO;
import org.oswh.sherly.model.OssConfigDO;
import org.springframework.stereotype.Repository;

import static org.oswh.sherly.common.enums.UsableEnum.ENABLE;

/**
 * @author 谷子毅
 * @date 2022/6/24
 */
@Repository
public interface OssConfigMapper extends SherlyMapper<OssConfigDO> {
    /**
     * 获取当前正启用的配置
     * @return
     */
    default OssConfigDO getEnable() {
        return selectOne(OssConfigDO::getUsable, ENABLE);
    }

    /**
     * 对象存储配置分页
     * @param dto
     * @return
     */
    default PageResult<OssConfigPageRespDTO> selectPage(OssConfigPageReqDTO dto) {
        return selectPage(dto, OssConfigPageRespDTO.class, null);
    }
}
