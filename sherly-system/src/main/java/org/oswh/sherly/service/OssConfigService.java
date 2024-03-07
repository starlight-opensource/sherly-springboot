package org.oswh.sherly.service;

import org.oswh.sherly.controller.dto.*;
import org.oswh.sherly.core.model.PageResult;

/**
 * @author 谷子毅
 * @date 2022/6/24
 */
public interface OssConfigService {

    PageResult<OssConfigPageRespDTO> listPage(OssConfigPageReqDTO dto);

    OssConfigRespDTO getOne(String configId);

    void saveOne(OssConfigInsertReqDTO dto);

    void updateOne(OssConfigUpdateReqDTO dto);

    void removeOne(String configId);

    void enableOne(String configId);

}
