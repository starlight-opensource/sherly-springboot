package com.guzi.sherly.common.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 分页请求对象，所有分页请求ReqDTO都需继承此类
 * @author 谷子毅
 * @date 2022/3/27
 */
@Data
public class PageQuery {
    /** 当前页 */
    @Schema(description = "当前页")
    private Integer current = 0;

    /** 页大小 */
    @Schema(description = "页大小")
    private Integer size = 10;
}
