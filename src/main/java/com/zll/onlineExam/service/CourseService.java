package com.zll.onlineExam.service;


import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.CourseDtoOut;
import com.zll.onlineExam.pojo.out.CourseDtoIn;

import java.util.List;

public interface CourseService {
    Resp<Void> addCourse(CourseDtoIn in);
    Resp<Void> updateCourse(CourseDtoIn in);
    Resp<Void> deleteCourse(CourseDtoIn in);
    Resp<List<CourseDtoOut>> listCourses(CourseDtoIn in);
}