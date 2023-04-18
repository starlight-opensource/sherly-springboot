package org.oswh.sherly.dao.oss;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.mapper.oss.OssConfigMapper;
import org.oswh.sherly.model.OssConfigDO;
import org.springframework.stereotype.Service;

import static org.oswh.sherly.common.enums.UsableEnum.ENABLE;


/**
 * @author 谷子毅
 * @date 2022/6/24
 */
@Service
public class OssConfigDao extends SherlyServiceImpl<OssConfigMapper, OssConfigDO> {

    /**
     * 获取当前正启用的配置
     * @return
     */
    public OssConfigDO getEnable() {
        LambdaQueryWrapper<OssConfigDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OssConfigDO::getUsable, ENABLE);
        return this.getOne(wrapper, false);
    }
}
