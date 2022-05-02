package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface CourseDao {
    void addCourse(Map in);
    void updateCourse(Map in);
    List<Map> listCourse(Map in);
    int listCoursesCount(Map in);
}