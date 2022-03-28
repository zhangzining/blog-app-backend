package com.zll.onlineExam.dao.impl;

import com.zll.onlineExam.dao.BaseDao;
import com.zll.onlineExam.dao.UserQuestionAnswerDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class UserQuestionAnswerDaoImpl extends BaseDao implements UserQuestionAnswerDao {
    @Override
    public void addUserQuestionAnswer(Map in) {
        int i = sqlTemplate.insert("UserQuestionAnswerDaoImpl.addUserQuestionAnswer",in);
        if (i<1){
            throw new MyDaoException("插入用户试卷答案记录失败");
        }
    }

    @Override
    public void addUserQuestionAnswers(Map in) {
        int i = sqlTemplate.insert("UserQuestionAnswerDaoImpl.addUserQuestionAnswers",in);
        if (i<1){
            throw new MyDaoException("批量插入用户试卷答案记录失败");
        }
    }

    @Override
    public void updateUserQuestionAnswer(Map in) {
        int i = sqlTemplate.update("UserQuestionAnswerDaoImpl.updateUserQuestionAnswer",in);
        if (i<1){
            throw new MyDaoException("更新用户试卷答案记录失败");
        }
    }

    @Override
    public List<Map> listUserQuestionAnswer(Map in) {
        List<Map> list = sqlTemplate.selectList("UserQuestionAnswerDaoImpl.listUserQuestionAnswers",in);
        return list;
    }

    @Override
    public int listUserQuestionAnswersCount(Map in) {
        List<Map> list = sqlTemplate.selectList("UserQuestionAnswerDaoImpl.listUserQuestionAnswersCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}