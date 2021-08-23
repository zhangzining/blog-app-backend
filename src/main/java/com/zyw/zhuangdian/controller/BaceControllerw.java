package com.zyw.zhuangdian.controller;

import com.alibaba.fastjson.JSONObject;
import com.zyw.zhuangdian.enums.CheckCondition;

public abstract class BaceControllerw {

    public void checkParam(JSONObject json,CheckCondition[] conditions){
        for (CheckCondition cc:conditions){
            if (!json.containsKey(cc.getCondition()) || json.getString(cc.getCondition())==null){
                throw new IllegalArgumentException(cc.getMsg());
            }
        }
    }
}
