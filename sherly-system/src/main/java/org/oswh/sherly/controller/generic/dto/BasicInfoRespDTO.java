package org.oswh.sherly.controller.generic.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/4/5
 */
@Data
public class BasicInfoRespDTO {
    /** 用户信息 */
    @Schema(description = "用户信息")
    private BasicUserInfoRespDTO basicUserInfoRespDTO;

    /** 角色信息 */
    @Schema(description = "角色信息")
    private List<BasicRoleInfoRespDTO> basicRoleInfoRespDTO;

    /** 菜单信息 */
    @Schema(description = "菜单信息")
    private List<BasicMenuInfoRespDTO> basicMenuInfoRespDTO;

    /** 权限信息 */
    @Schema(description = "权限信息")
    private List<String> basicPermissionRespDTO;
}
