package org.oswh.sherly.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.enums.UsableEnum;
import org.oswh.sherly.common.model.BaseModel;

/**
 * @author 谷子毅
 * @date 2022/12/4
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ge_schedule_task")
public class ScheduleTaskDO extends BaseModel {

    /** 定时任务编号 */
    @TableId(type = IdType.ASSIGN_ID)
    private String scheduleTaskId;

    /** 定时任务名称 */
    private String scheduleTaskName;

    /** 调用类及方法 */
    private String invokeClassAndMethod;

    /** 调用参数 */
    private String invokeParam;

    /** corn表达式 */
    private String cronExpression;

    /** 可用性 */
    private UsableEnum usable;

    /** 描述 */
    private String description;
}
