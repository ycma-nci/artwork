package com.artwork.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PublishScope {

    PUBLIC("public", "公开"),
    PRIVATE("private", "仅自己可见");

    @EnumValue
    private final String value;

    @JsonValue
    private final String desc;

    PublishScope(String value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    public String getValue() {
        return value;
    }

    public String getDesc() {
        return desc;
    }
}
