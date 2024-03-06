package org.oswh.sherly.manager;

import org.oswh.sherly.controller.dto.OssFilePageReqDTO;
import org.oswh.sherly.controller.dto.OssFilePageRespDTO;
import org.oswh.sherly.core.model.PageResult;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author 谷子毅
 * @date 2022/6/26
 */
public interface OssManager {

    String uploadOne(MultipartFile file, String prefix);

    String directUploadOne(String fileName);

    void removeOne(String fileId);

    byte[] downloadOne(String path);

    PageResult<OssFilePageRespDTO> listPage(OssFilePageReqDTO dto);

    String accessUrl(String path);

}
