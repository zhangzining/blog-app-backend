package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.HomeworkDtoIn;
import com.zll.onlineExam.pojo.in.QuestionDtoIn;
import com.zll.onlineExam.pojo.out.QuestionDtoOut;

import java.util.List;

public interface QuestionService {
    Resp<Void> addQuestion(QuestionDtoIn in);
    Resp<Void> addQuestions(HomeworkDtoIn in);
    Resp<Void> updateQuestion(QuestionDtoIn in);
    Resp<Void> deleteQuestion(QuestionDtoIn in);
    Resp<List<QuestionDtoOut>> listQuestions(QuestionDtoIn in);
}