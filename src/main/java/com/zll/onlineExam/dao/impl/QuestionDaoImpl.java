package com.zll.onlineExam.dao.impl;

import com.zll.onlineExam.dao.QuestionDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import com.zll.onlineExam.dao.BaseDao;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class QuestionDaoImpl extends BaseDao implements QuestionDao {
    @Override
    public void addQuestion(Map in) {
        int i = sqlTemplate.insert("QuestionDaoImpl.addQuestion",in);
        if (i<1){
            throw new MyDaoException("插入题目记录失败");
        }
    }

    @Override
    public void addQuestions(Map in) {
        int i = sqlTemplate.insert("QuestionDaoImpl.addQuestions",in);
        if (i<1){
            throw new MyDaoException("插入题目记录失败");
        }
    }

    @Override
    public void updateQuestion(Map in) {
        int i = sqlTemplate.update("QuestionDaoImpl.updateQuestion",in);
        if (i<1){
            throw new MyDaoException("更新题目记录失败");
        }
    }

    @Override
    public List<Map> listQuestion(Map in) {
        List<Map> list = sqlTemplate.selectList("QuestionDaoImpl.listQuestions",in);
        return list;
    }

    @Override
    public int listQuestionsCount(Map in) {
        List<Map> list = sqlTemplate.selectList("QuestionDaoImpl.listQuestionsCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}
