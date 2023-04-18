package org.oswh.sherly.dao.oss;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.common.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.oss.dto.OssFilePageReqDTO;
import org.oswh.sherly.mapper.oss.OssFileMapper;
import org.oswh.sherly.model.OssFileDO;
import org.springframework.stereotype.Service;

/**
 * @author 谷子毅
 * @date 2022/6/29
 */
@Service
public class OssFileDao extends SherlyServiceImpl<OssFileMapper, OssFileDO> {
    /**
     * 文件分页
     * @param dto
     * @return
     */
    public IPage<OssFileDO> listPage(OssFilePageReqDTO dto) {
        SherlyLambdaQueryWrapper<OssFileDO> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper
                .likeIfExist(OssFileDO::getFileName, dto.getFileName())
                .likeIfExist(OssFileDO::getPath, dto.getPath())
                .betweenIfExist(OssFileDO::getCreateTime, dto.getBeginTime(), dto.getEndTime())
                .orderByDesc(OssFileDO::getFileId);
        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
    }
}
