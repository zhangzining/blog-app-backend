package com.zll.onlineExam.dao.impl;

import com.zll.onlineExam.dao.HistoryDao;
import com.zll.onlineExam.dao.BaseDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class HistoryDaoImpl extends BaseDao implements HistoryDao {
    @Override
    public void addHistory(Map in) {
        int i = sqlTemplate.insert("HistoryDaoImpl.addHistory",in);
        if (i<1){
            throw new MyDaoException("插入文章记录失败");
        }
    }

    @Override
    public void updateHistory(Map in) {
        int i = sqlTemplate.update("HistoryDaoImpl.updateHistory",in);
        if (i<1){
            throw new MyDaoException("更新文章记录失败");
        }
    }

    @Override
    public List<Map> listHistory(Map in) {
        List<Map> list = sqlTemplate.selectList("HistoryDaoImpl.listHistories",in);
        return list;
    }

    @Override
    public int listHistoriesCount(Map in) {
        List<Map> list = sqlTemplate.selectList("HistoryDaoImpl.listHistoriesCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}

