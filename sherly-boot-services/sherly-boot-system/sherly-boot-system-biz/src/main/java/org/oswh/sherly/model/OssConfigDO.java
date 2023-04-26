package org.oswh.sherly.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.BaseModel;
import org.oswh.sherly.common.modules.oss.client.OssClientConfig;

/**
 * @author 谷子毅
 * @date 2022/6/11
 */
@Data
@TableName(value = "sys_oss_config", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class OssConfigDO extends BaseModel {
    /** 配置编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String configId;

    /** 配置名称 */
    private String configName;

    /** 存储方式[enum] */
    private Integer type;

    /** 描述 */
    private String description;

    /** 可用性 */
    private UsableEnum usable;

    /** 具体配置 */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private OssClientConfig config;
}
