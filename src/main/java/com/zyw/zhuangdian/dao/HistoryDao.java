package com.zyw.zhuangdian.dao;

import java.util.List;
import java.util.Map;

public interface HistoryDao {
    void addHistory(Map in);
    void updateHistory(Map in);
    List<Map> listHistory(Map in);
    int listHistoriesCount(Map in);
}
