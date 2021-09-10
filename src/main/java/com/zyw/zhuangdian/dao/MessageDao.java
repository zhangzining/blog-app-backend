package com.zyw.zhuangdian.dao;

import java.util.List;
import java.util.Map;

public interface MessageDao {
    void addMessage(Map in);
    void updateMessage(Map in);
    List<Map> listMessages(Map in);
    int listMessagesCount(Map in);
}
