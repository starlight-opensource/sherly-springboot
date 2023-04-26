package org.oswh.sherly.mapper.oss;

import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.common.modules.mybatisplus.wrapper.SherlyLambdaQueryWrapper;
import org.oswh.sherly.controller.oss.dto.OssFilePageReqDTO;
import org.oswh.sherly.controller.oss.dto.OssFilePageRespDTO;
import org.oswh.sherly.model.OssFileDO;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/6/29
 */
@Repository
public interface OssFileMapper extends SherlyMapper<OssFileDO> {
    /**
     * 对象存储文件分页
     * @param dto
     * @return
     */
    default PageResult<OssFilePageRespDTO> listPage(OssFilePageReqDTO dto) {
        return selectPage(dto, OssFilePageRespDTO.class, new SherlyLambdaQueryWrapper<OssFileDO>()
                .likeIfExist(OssFileDO::getFileName, dto.getFileName())
                .likeIfExist(OssFileDO::getPath, dto.getPath())
                .betweenIfExist(OssFileDO::getCreateTime, dto.getBeginTime(), dto.getEndTime())
                .orderByDesc(OssFileDO::getFileId));
    }
}
