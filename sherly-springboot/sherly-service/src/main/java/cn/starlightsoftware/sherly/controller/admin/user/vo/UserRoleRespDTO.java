package cn.starlightsoftware.sherly.controller.admin.user.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2024/5/13
 */
@Data
public class UserRoleRespDTO {

    @Schema(description = "角色编号")
    private List<String> roleIds;

}
