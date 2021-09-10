package com.zyw.zhuangdian.dao.impl;

import com.zyw.zhuangdian.dao.BaseDao;
import com.zyw.zhuangdian.dao.CommentDao;
import com.zyw.zhuangdian.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class CommentDaoImpl extends BaseDao implements CommentDao {
    @Override
    public void addComment(Map in) {
        int i = sqlTemplate.insert("CommentDaoImpl.addComment",in);
        if (i<1){
            throw new MyDaoException("插入评论记录失败");
        }
    }

    @Override
    public void updateComment(Map in) {
        int i = sqlTemplate.update("CommentDaoImpl.updateComment",in);
        if (i<1){
            throw new MyDaoException("更新评论记录失败");
        }
    }

    @Override
    public List<Map> listComments(Map in) {
        List<Map> list = sqlTemplate.selectList("CommentDaoImpl.listComments",in);
        return list;
    }

    @Override
    public int listCommentsCount(Map in) {
        List<Map> list = sqlTemplate.selectList("CommentDaoImpl.listCommentsCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}
