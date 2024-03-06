package org.oswh.sherly.manager.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import lombok.SneakyThrows;
import org.oswh.sherly.controller.dto.OssFilePageReqDTO;
import org.oswh.sherly.controller.dto.OssFilePageRespDTO;
import org.oswh.sherly.core.model.PageResult;
import org.oswh.sherly.core.modules.exception.BizException;
import org.oswh.sherly.core.modules.oss.client.OssClient;
import org.oswh.sherly.core.modules.oss.client.OssClientFactory;
import org.oswh.sherly.core.modules.projectconfig.util.GlobalPropertiesUtil;
import org.oswh.sherly.core.modules.security.util.SecurityUtil;
import org.oswh.sherly.manager.OssManager;
import org.oswh.sherly.mapper.OssConfigMapper;
import org.oswh.sherly.mapper.OssFileMapper;
import org.oswh.sherly.model.OssConfigDO;
import org.oswh.sherly.model.OssFileDO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

import static org.oswh.sherly.core.modules.exception.enums.AdminErrorEnum.NO_OSS_CONFIG;

/**
 * @author 谷子毅
 * @date 2024/3/6
 */
@Service
public class OssManagerImpl implements OssManager {

    @Resource
    private OssFileMapper ossFileMapper;

    @Resource
    private OssClientFactory ossClientFactory;

    @Resource
    private OssConfigMapper ossConfigMapper;

    /**
     * 文件上传
     * @param file
     * @param prefix
     */
    @Override
    @SneakyThrows
    public String uploadOne(MultipartFile file, String prefix) {
        OssClient ossClient = this.getOssClient();
        if (ossClient == null) {
            throw new BizException(NO_OSS_CONFIG);
        }
        // 1. 获取文件后缀
        String fileName = file.getOriginalFilename();
        String suffix = FileUtil.getSuffix(fileName);

        // 2. 生成文件相对路径
        String relativePath = IdUtil.randomUUID() + "." + suffix;

        // 3. 如果path不为空，则只进行对象的保存
        if (StrUtil.isNotBlank(prefix)) {
            relativePath = prefix + relativePath;
            ossClient.upload(file.getBytes(), relativePath);
            return relativePath;
        }

        // 4. 如果path为空，则还需记录保存信息
        ossClient.upload(file.getBytes(), relativePath);
        OssFileDO ossFileDO = new OssFileDO();
        ossFileDO.setFileType(suffix);
        ossFileDO.setFileName(fileName);
        ossFileDO.setPath(relativePath);
        ossFileDO.setSize((int) file.getSize());
        ossFileMapper.insert(ossFileDO);

        return relativePath;
    }

    /**
     * 文件直传
     * @param fileName
     * @return
     */
    @Override
    public String directUploadOne(String fileName) {
        OssClient ossClient = this.getOssClient();
        if (ossClient == null) {
            throw new BizException(NO_OSS_CONFIG);
        }
        String suffix = FileUtil.getSuffix(fileName);
        String relativePath = IdUtil.randomUUID() + "." + suffix;
        return ossClient.directUploadOne(relativePath);
    }

    /**
     * 文件删除
     * @param fileId
     */
    @Override
    @SneakyThrows
    public void removeOne(String fileId) {
        ossFileMapper.deleteById(fileId);
    }

    /**
     * 文件下载
     * @param path
     * @return
     */
    @Override
    @SneakyThrows
    public byte[] downloadOne(String path) {
        OssClient ossClient = this.getOssClient();
        return ossClient.download(path);
    }

    /**
     * 文件分页
     * @param dto
     * @return
     */
    @Override
    public PageResult<OssFilePageRespDTO> listPage(OssFilePageReqDTO dto) {
        OssClient ossClient = this.getOssClient();
        if (ossClient == null) {
            return PageResult.buildEmpty();
        }
        return ossFileMapper.listPage(dto);
    }

    /**
     * 获取对象存储服务客户端
     * @return
     */
    private OssClient getOssClient() {
        OssClient ossClient = ossClientFactory.getOssClient(SecurityUtil.getTenantCode());
        if (ossClient == null) {
            OssConfigDO ossConfigDO = ossConfigMapper.getEnable();
            if (ossConfigDO == null) {
                return null;
            }
            return ossClientFactory.createOssClient(SecurityUtil.getTenantCode(), ossConfigDO.getConfig());
        }
        return ossClient;
    }

    /**
     * 文件链接（如果是S3的话是带过期时间、带url参数签名认证的url）
     * @param path
     * @return
     */
    @SneakyThrows
    @Override
    public String accessUrl(String path) {
        if (StrUtil.isBlank(path)) {
            return GlobalPropertiesUtil.SHERLY_PROPERTIES.getDefaultAvatar();
        }
        OssClient ossClient = this.getOssClient();
        return ossClient.getAccessUrl(path);
    }

}
