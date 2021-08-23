package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.UserIn;
import com.zyw.zhuangdian.pojo.out.UserOut;

import java.util.List;

public interface UserService {
    Resp<Void> addUser(UserIn user);
    Resp<Void> updateUser(UserIn user);
    Resp<Void> deleteUser(UserIn user);
    Resp<List<UserOut>> listUsers(UserIn user);
}
