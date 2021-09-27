package com.zyw.zhuangdian.dao;

import java.util.List;
import java.util.Map;

public interface ConstantDao {
    void addConstant(Map in);
    void updateConstant(Map in);
    List<Map> listConstant(Map in);
    int listConstantsCount(Map in);
}
