package com.zyw.zhuangdian.dao;

import com.zyw.zhuangdian.pojo.out.MessageDtoOut;

import java.util.List;
import java.util.Map;

public interface MessageDao {
    void addMessage(Map in);
    void updateMessage(Map in);
    void readMessages(Map in);
    void unreadMessages(Map in);
    List<Map> listMessages(Map in);
    int listMessagesCount(Map in);
    int listUnreadMessageCount(Map in);
    List<Map> listUnreadMessages(Map in);
}
