package com.zll.onlineExam.service;


import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.HomeworkDtoIn;
import com.zll.onlineExam.pojo.out.HomeworkDtoOut;

import java.util.List;

public interface HomeworkService {
    Resp<Void> addHomework(HomeworkDtoIn in);
    Resp<Void> updateHomework(HomeworkDtoIn in);
    Resp<Void> deleteHomework(HomeworkDtoIn in);
    Resp<List<HomeworkDtoOut>> listHomeworks(HomeworkDtoIn in);
    Resp<HomeworkDtoOut> listHomeworkQuestions(HomeworkDtoIn in);
}