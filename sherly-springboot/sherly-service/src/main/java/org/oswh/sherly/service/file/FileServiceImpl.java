package org.oswh.sherly.service.file;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import lombok.SneakyThrows;
import org.oswh.sherly.config.MinioConfig;
import org.oswh.sherly.controller.admin.file.vo.FileUploadRespVO;
import org.oswh.sherly.mapper.file.FileMapper;
import org.oswh.sherly.model.file.FileDO;
import org.oswh.sherly.service.file.FileService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * @author 谷子毅
 * @date 2024/5/27
 */
@Service
public class FileServiceImpl implements FileService {

    @Resource
    private MinioConfig minioConfig;

    @Resource
    private MinioClient minioClient;

    @Resource
    private FileMapper fileMapper;

    @Override
    @SneakyThrows
    public FileUploadRespVO upload(MultipartFile file, String path) {

        String finalName = IdUtil.randomUUID() + "." + FileUtil.getSuffix(file.getOriginalFilename());
        String finalPath = path + "/" + DateUtil.today() + "/" + finalName;

        minioClient.putObject(
                PutObjectArgs
                        .builder()
                        .bucket(minioConfig.getBucketName())
                        .object(finalPath)
                        .stream(file.getInputStream(), file.getSize(), -1)
                        .build()
        );

        fileMapper.insert(new FileDO()
                .setOriginalName(file.getOriginalFilename())
                .setPath(finalPath)
                .setUrl(minioConfig.getStaticDomain() + finalPath)
                .setSuffix(FileUtil.getSuffix(file.getOriginalFilename()))
                .setSize(file.getSize())
        );

        return new FileUploadRespVO().setAccessUrl(minioConfig.getStaticDomain() + finalPath);
    }
}
