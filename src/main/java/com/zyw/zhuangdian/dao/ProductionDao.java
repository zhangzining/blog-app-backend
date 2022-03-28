package com.zyw.zhuangdian.dao;

import java.util.List;
import java.util.Map;

public interface ProductionDao {
    void addProduction(Map in);
    void updateProduction(Map in);
    List<Map> listProductions(Map in);
    int listProductionsCount(Map in);
    void addExchangeProduction(Map in);
    List<Map> listUserProductions(Map in);
    int listUserProductionsCount(Map in);
}
