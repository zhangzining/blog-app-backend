package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface HomeworkDao {
    void addHomework(Map in);
    void updateHomework(Map in);
    List<Map> listHomework(Map in);
    int listHomeworksCount(Map in);
}