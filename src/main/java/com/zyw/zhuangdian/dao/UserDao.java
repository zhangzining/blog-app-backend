package com.zyw.zhuangdian.dao;

import java.util.List;
import java.util.Map;

public interface UserDao{
    void addUser(Map in);
    void updateUser(Map in);
    List<Map> listUsersForLogin(Map in);
    List<Map> listUsers(Map in);
    int listUsersCountForLogin(Map in);
    int listUsersCount(Map in);
}
