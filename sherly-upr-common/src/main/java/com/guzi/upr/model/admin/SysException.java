package com.guzi.upr.model.admin;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 异常表
 * </p>
 *
 * @author author
 * @since 2022-08-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("sys_exception")
@ApiModel(value="SysException对象", description="异常表")
public class SysException implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "模块类型")
    private Integer modelType;

    @ApiModelProperty(value = "模块名称")
    private String modelName;

    @ApiModelProperty(value = "模块描述")
    private String modelDesception;

    @ApiModelProperty(value = "异常编号")
    private String exceptionCode;

    @ApiModelProperty(value = "异常提示")
    private String execptionTip;

    @ApiModelProperty(value = "异常描述")
    private String exceptionDesception;


}
