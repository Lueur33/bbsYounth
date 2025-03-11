package com.example.common.enums;

public enum CollectModuleEnum {
    BLOG("博客"),
    ACTIVITY("活动");

    private String value;

    public String getValue() {
        return value;
    }

    CollectModuleEnum(String value){
        this.value=value;
    }
}
