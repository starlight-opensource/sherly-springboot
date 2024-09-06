package cn.starlightsoftware.sherly.db.model.file;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import cn.starlightsoftware.sherly.model.BaseModel;

/**
 * @author 谷子毅
 * @date 2024/5/28
 */
@Data
@TableName("infra_file")
public class FileDO extends BaseModel {

    /** 文件编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String fileId;

    /** 原文件名 */
    private String originalName;

    /** 存储路径 */
    private String path;

    /** 访问地址 */
    private String url;

    /** 文件后缀 */
    private String suffix;

    /** 文件大小 */
    private Long size;

}
