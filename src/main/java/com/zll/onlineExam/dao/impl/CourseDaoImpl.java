package com.zll.onlineExam.dao.impl;

import com.zll.onlineExam.dao.BaseDao;
import com.zll.onlineExam.dao.CourseDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class CourseDaoImpl extends BaseDao implements CourseDao {
    @Override
    public void addCourse(Map in) {
        int i = sqlTemplate.insert("CourseDaoImpl.addCourse",in);
        if (i<1){
            throw new MyDaoException("插入课程记录失败");
        }
    }

    @Override
    public void updateCourse(Map in) {
        int i = sqlTemplate.update("CourseDaoImpl.updateCourse",in);
        if (i<1){
            throw new MyDaoException("更新课程记录失败");
        }
    }

    @Override
    public List<Map> listCourse(Map in) {
        List<Map> list = sqlTemplate.selectList("CourseDaoImpl.listCourses",in);
        return list;
    }

    @Override
    public int listCoursesCount(Map in) {
        List<Map> list = sqlTemplate.selectList("CourseDaoImpl.listCoursesCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}