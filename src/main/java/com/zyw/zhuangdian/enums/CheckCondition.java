package com.zyw.zhuangdian.enums;

public class CheckCondition {
    private String condition;
    private String msg;

    public CheckCondition(String condition, String msg) {
        this.condition = condition;
        this.msg = msg;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
