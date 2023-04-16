package org.oswh.sherly.other.security.model;

import lombok.Data;
import org.oswh.sherly.model.UserOnline;

import java.util.List;

/**
 * SecurityModel缓存
 *
 * @author 谷子毅
 * @date 2022/5/23
 */
@Data
public class RedisSecurityModel {

    private SecurityModel securityModel;

    private List<String> permissions;

    private UserOnline userOnline;
}
