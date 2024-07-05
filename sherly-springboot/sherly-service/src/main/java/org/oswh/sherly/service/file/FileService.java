package org.oswh.sherly.service.file;

import org.oswh.sherly.controller.admin.file.vo.FileUploadRespVO;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author 谷子毅
 * @date 2024/5/27
 */
public interface FileService {

    /**
     * 文件上传
     * @param file
     * @param path
     * @return
     */
    FileUploadRespVO upload(MultipartFile file, String path);

}
