package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface UserQuestionAnswerDao {
    void addUserQuestionAnswer(Map in);
    void addUserQuestionAnswers(Map in);
    void updateUserQuestionAnswer(Map in);
    List<Map> listUserQuestionAnswer(Map in);
    int listUserQuestionAnswersCount(Map in);
}