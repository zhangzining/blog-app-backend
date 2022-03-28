package com.zll.onlineExam.dao.impl;

import com.zll.onlineExam.dao.ApproveDao;
import com.zll.onlineExam.dao.BaseDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class ApproveDaoImpl extends BaseDao implements ApproveDao {
    @Override
    public void addApprove(Map in) {
        int i = sqlTemplate.insert("ApproveDaoImpl.addApprove",in);
        if (i<1){
            throw new MyDaoException("插入点赞记录失败");
        }
    }

    @Override
    public void updateApprove(Map in) {
        int i = sqlTemplate.update("ApproveDaoImpl.updateApprove",in);
        if (i<1){
            throw new MyDaoException("更新点赞记录失败");
        }
    }

    @Override
    public void deleteApprove(Map in) {
        int i = sqlTemplate.delete("ApproveDaoImpl.deleteApprove",in);
        if (i!=1){
            throw new MyDaoException("删除点赞记录失败");
        }
    }

    @Override
    public List<Map> listApproves(Map in) {
        List<Map> list = sqlTemplate.selectList("ApproveDaoImpl.listApproves",in);
        return list;
    }

    @Override
    public int listApprovesCount(Map in) {
        List<Map> list = sqlTemplate.selectList("ApproveDaoImpl.listApprovesCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}