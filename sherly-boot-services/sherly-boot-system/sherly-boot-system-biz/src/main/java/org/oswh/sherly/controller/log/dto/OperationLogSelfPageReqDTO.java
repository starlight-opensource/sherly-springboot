package org.oswh.sherly.controller.log.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.oswh.sherly.common.model.PageQuery;

/**
 * @author 谷子毅
 * @date 2022/8/1
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OperationLogSelfPageReqDTO extends PageQuery {
}
