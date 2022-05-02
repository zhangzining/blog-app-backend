package com.zll.onlineExam.dao.impl;

import com.zll.onlineExam.dao.BaseDao;
import com.zll.onlineExam.dao.HomeworkDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class HomeworkDaoImpl extends BaseDao implements HomeworkDao {
    @Override
    public void addHomework(Map in) {
        int i = sqlTemplate.insert("HomeworkDaoImpl.addHomework",in);
        if (i<1){
            throw new MyDaoException("插入作业记录失败");
        }
    }

    @Override
    public void updateHomework(Map in) {
        int i = sqlTemplate.update("HomeworkDaoImpl.updateHomework",in);
        if (i<1){
            throw new MyDaoException("更新作业记录失败");
        }
    }

    @Override
    public List<Map> listHomework(Map in) {
        List<Map> list = sqlTemplate.selectList("HomeworkDaoImpl.listHomeworks",in);
        return list;
    }

    @Override
    public int listHomeworksCount(Map in) {
        List<Map> list = sqlTemplate.selectList("HomeworkDaoImpl.listHomeworksCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}