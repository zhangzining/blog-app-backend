package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface QuestionDao {
    void addQuestion(Map in);
    void addQuestions(Map in);
    void updateQuestion(Map in);
    List<Map> listQuestion(Map in);
    int listQuestionsCount(Map in);
}