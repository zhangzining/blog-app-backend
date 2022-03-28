package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface MenuDao {
    void addMenu(Map in);
    void updateMenu(Map in);
    List<Map> listMenus(Map in);
    int listMenusCount(Map in);
}
