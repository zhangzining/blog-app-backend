package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.HomeworkDtoIn;
import com.zll.onlineExam.pojo.in.UserQuestionAnswerDtoIn;
import com.zll.onlineExam.pojo.out.UserQuestionAnswerDtoOut;

import java.util.List;

public interface UserQuestionAnswerService {
    Resp<Void> addUserQuestionAnswer(UserQuestionAnswerDtoIn in);
    Resp<Void> addUserQuestionAnswers(HomeworkDtoIn in);
    Resp<Void> updateUserQuestionAnswer(UserQuestionAnswerDtoIn in);
    Resp<Void> deleteUserQuestionAnswer(UserQuestionAnswerDtoIn in);
    Resp<List<UserQuestionAnswerDtoOut>> listUserQuestionAnswers(UserQuestionAnswerDtoIn in);
}