package cn.starlightsoftware.sherly.service.file;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.starlightsoftware.sherly.controller.admin.file.vo.*;
import cn.starlightsoftware.sherly.db.mapper.file.FileMapper;
import cn.starlightsoftware.sherly.db.model.file.FileDO;
import cn.starlightsoftware.sherly.framework.oss.config.OssProperties;
import cn.starlightsoftware.sherly.framework.utils.StreamUtil;
import io.minio.*;
import io.minio.http.Method;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * @author 谷子毅
 */
@Service
public class FileServiceImpl implements FileService {

    @Resource
    private OssProperties ossProperties;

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
                        .bucket(ossProperties.getBucketName())
                        .object(finalPath)
                        .stream(file.getInputStream(), file.getSize(), -1)
                        .build()
        );

        fileMapper.insert(new FileDO()
                .setOriginalName(file.getOriginalFilename())
                .setPath(finalPath)
                .setUrl(ossProperties.getStaticDomain() + finalPath)
                .setSuffix(FileUtil.getSuffix(file.getOriginalFilename()))
                .setSize(file.getSize())
        );

        return new FileUploadRespVO()
                .setAccessUrl(ossProperties.getStaticDomain() + ossProperties.getBucketName() + finalPath);
    }

    @Override
    @SneakyThrows
    public void download(FileDownloadReqVO reqVO, HttpServletResponse response) {
        FileDO fileDO = fileMapper.selectById(reqVO.getFileId());
        GetObjectResponse fileInputStream = minioClient.getObject(GetObjectArgs.builder()
                .bucket(ossProperties.getBucketName())
                .object(fileDO.getPath())
                .build());
        response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileDO.getOriginalName(), "UTF-8"));
        IoUtil.copy(fileInputStream, response.getOutputStream());
    }

    @Override
    @SneakyThrows
    public FilePreSignedRespVO preSigned(FilePreSignedReqVO reqVO) {

        String preSignedUrl = minioClient.getPresignedObjectUrl(GetPresignedObjectUrlArgs.builder()
                .method(Method.PUT)
                .bucket(ossProperties.getBucketName())
                .object(StrUtil.removePrefix(reqVO.getPath(), "/"))
                .expiry(10, TimeUnit.MINUTES)
                .build());
        return new FilePreSignedRespVO()
                .setPreSignedUrl(preSignedUrl)
                .setAccessUrl(ossProperties.getStaticDomain() + "/" + ossProperties.getBucketName() + reqVO.getPath());
    }

    @Override
    public String record(FileRecordReqVO reqVO) {
        FileDO file = BeanUtil.copyProperties(reqVO, FileDO.class);
        fileMapper.insert(file);
        return file.getFileId();
    }

    @Override
    public List<String> access(List<String> fileIds) {
        return StreamUtil.toList(fileMapper.selectBatchIds(fileIds), FileDO::getUrl);
    }
}
