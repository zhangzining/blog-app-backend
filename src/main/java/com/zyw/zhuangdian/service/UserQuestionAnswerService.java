package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.PaperDtoIn;
import com.zyw.zhuangdian.pojo.in.UserQuestionAnswerDtoIn;
import com.zyw.zhuangdian.pojo.out.UserQuestionAnswerDtoOut;

import java.util.List;

public interface UserQuestionAnswerService {
    Resp<Void> addUserQuestionAnswer(UserQuestionAnswerDtoIn in);
    Resp<Void> addUserQuestionAnswers(PaperDtoIn in);
    Resp<Void> updateUserQuestionAnswer(UserQuestionAnswerDtoIn in);
    Resp<Void> deleteUserQuestionAnswer(UserQuestionAnswerDtoIn in);
    Resp<List<UserQuestionAnswerDtoOut>> listUserQuestionAnswers(UserQuestionAnswerDtoIn in);
}