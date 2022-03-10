package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.PaperDtoIn;
import com.zyw.zhuangdian.pojo.in.QuestionDtoIn;
import com.zyw.zhuangdian.pojo.out.QuestionDtoOut;

import java.util.List;

public interface QuestionService {
    Resp<Void> addQuestion(QuestionDtoIn in);
    Resp<Void> addQuestions(PaperDtoIn in);
    Resp<Void> updateQuestion(QuestionDtoIn in);
    Resp<Void> deleteQuestion(QuestionDtoIn in);
    Resp<List<QuestionDtoOut>> listQuestions(QuestionDtoIn in);
}