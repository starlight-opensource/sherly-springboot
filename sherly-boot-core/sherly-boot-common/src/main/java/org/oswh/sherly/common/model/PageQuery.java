package org.oswh.sherly.common.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

/**
 * 分页请求对象，所有分页请求ReqDTO都需继承此类
 * @author 谷子毅
 * @date 2022/3/27
 */
@Data
public class PageQuery {
    /** 当前页 */
    @Schema(description = "当前页")
    @Min(value = 1)
    private Integer current = 0;

    /** 页大小 */
    @Schema(description = "页大小")
    @Min(value = 1)
    @Max(value = 100)
    private Integer size = 10;
}
