package com.zyw.zhuangdian.dao.impl;

import com.zyw.zhuangdian.dao.BaseDao;
import com.zyw.zhuangdian.dao.UserPaperScoreDao;
import com.zyw.zhuangdian.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class UserPaperScoreDaoImpl extends BaseDao implements UserPaperScoreDao {
    @Override
    public void addUserPaperScore(Map in) {
        int i = sqlTemplate.insert("UserPaperScoreDaoImpl.addUserPaperScore",in);
        if (i<1){
            throw new MyDaoException("插入用户试卷成绩记录失败");
        }
    }

    @Override
    public void updateUserPaperScore(Map in) {
        int i = sqlTemplate.update("UserPaperScoreDaoImpl.updateUserPaperScore",in);
        if (i<1){
            throw new MyDaoException("更新用户试卷成绩记录失败");
        }
    }

    @Override
    public List<Map> listUserPaperScore(Map in) {
        List<Map> list = sqlTemplate.selectList("UserPaperScoreDaoImpl.listUserPaperScores",in);
        return list;
    }

    @Override
    public int listUserPaperScoresCount(Map in) {
        List<Map> list = sqlTemplate.selectList("UserPaperScoreDaoImpl.listUserPaperScoresCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}