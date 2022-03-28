package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.in.SubscribeDtoIn;
import com.zll.onlineExam.pojo.out.UserDtoOut;
import com.zll.onlineExam.pojo.Resp;

import java.util.List;

public interface SubscribeService {
    Resp<Void> addSubscribe(SubscribeDtoIn in);
    Resp<Void> updateSubscribe(SubscribeDtoIn in);
    Resp<Void> deleteSubscribe(SubscribeDtoIn in);
    Resp<List<UserDtoOut>> listSubscribes(SubscribeDtoIn in);
    Resp<List<UserDtoOut>> listSubscribers(SubscribeDtoIn in);
    Resp<Integer> listSubscribesCount(SubscribeDtoIn in);
}
