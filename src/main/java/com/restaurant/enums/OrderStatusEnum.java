package com.restaurant.enums;

public enum OrderStatusEnum {

    ONGOING(1, "进行中"),
    FINISHED(2, "已完成"),
    CANCELED(3, "已取消");

    private final int code;
    private final String desc;

    OrderStatusEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    // 根据 code 获取枚举
    public static OrderStatusEnum fromCode(Integer code) {
        if (code == null) return null;
        for (OrderStatusEnum e : values()) {
            if (e.code == code) return e;
        }
        return null; // 可改为抛异常，看你需求
    }
}