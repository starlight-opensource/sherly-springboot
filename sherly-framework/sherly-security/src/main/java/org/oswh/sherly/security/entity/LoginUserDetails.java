package org.oswh.sherly.security.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginUserDetails {

    /** 用户编号 */
    private String userId;

    /** 租户代码 */
    private String tenantCode;

    /** 特殊操作数据库代码 */
    private String operateTenantCode;

    /** 用户账号 */
    private String username;

    /** 手机号 */
    private String phone;

    /** 部门名称 */
    private String departmentName;

    /** 权限 */
    private Set<String> scopes;

    /** 会话编号 */
    private String sessionId;

    /** 其他信息 */
    private Map<String, Object> context;

}
