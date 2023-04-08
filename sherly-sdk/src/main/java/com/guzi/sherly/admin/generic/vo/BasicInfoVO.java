package com.guzi.sherly.admin.generic.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/4/5
 */
@Data
public class BasicInfoVO {
    /** 用户信息 */
    @Schema(description = "用户信息")
    private BasicUserInfoVO basicUserInfoVO;

    /** 角色信息 */
    @Schema(description = "角色信息")
    private List<BasicRoleInfoVO> basicRoleInfoVO;

    /** 菜单信息 */
    @Schema(description = "菜单信息")
    private List<BasicMenuInfoVO> basicMenuInfoVO;

    /** 权限信息 */
    @Schema(description = "权限信息")
    private List<String> basicPermissionVO;
}
