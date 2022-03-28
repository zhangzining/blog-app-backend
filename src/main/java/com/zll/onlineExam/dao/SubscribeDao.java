package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface SubscribeDao {
    void addSubscribe(Map in);
    void updateSubscribe(Map in);
    void deleteSubscribe(Map in);
    List<Map> listSubscribes(Map in);
    List<Map> listSubscribers(Map in);
    int listSubscribesCount(Map in);

}
