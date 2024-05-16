package org.oswh.sherly.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author 谷子毅
 * @date 2023/3/21
 */
@Getter
@AllArgsConstructor
public enum PermissionTypeEnum {
    /** 目录 */
    DIR(0, "DIR"),
    /** 菜单 */
    MENU(1, "MENU"),
    /** 按钮 */
    BUTTON(2, "BUTTON"),
    ;

    @EnumValue
    private final Integer value;
    @JsonValue
    private final String key;
}
