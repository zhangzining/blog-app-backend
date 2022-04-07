package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.in.UserDtoIn;
import com.zll.onlineExam.pojo.out.UserDtoOut;
import com.zll.onlineExam.pojo.Resp;

import java.util.List;

public interface UserService {
    Resp<Void> addUser(UserDtoIn user);
    Resp<Void> updateUser(UserDtoIn user);
    Resp<Void> deleteUser(UserDtoIn user);
    Resp<List<UserDtoOut>> listUsers(UserDtoIn user);
    Resp<List<UserDtoOut>> listUsersRanking(UserDtoIn user);
    Resp<List<UserDtoOut>> listUsersForLogin(UserDtoIn user);

}
