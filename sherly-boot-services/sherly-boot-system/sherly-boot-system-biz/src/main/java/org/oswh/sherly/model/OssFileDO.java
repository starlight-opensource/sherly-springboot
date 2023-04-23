package org.oswh.sherly.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.BaseModel;

/**
 * @author 谷子毅
 * @date 2022/6/26
 */
@Data
@TableName("sys_oss_file")
@EqualsAndHashCode(callSuper = true)
public class OssFileDO extends BaseModel {
    /** 文件编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String fileId;

    /** 文件名称 */
    private String fileName;

    /** 文件相对路径 */
    private String path;

    /** 文件类型 */
    private String fileType;

    /** 文件大小 */
    private Integer size;

}
