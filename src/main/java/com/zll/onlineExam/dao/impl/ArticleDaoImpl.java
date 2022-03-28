package com.zll.onlineExam.dao.impl;

import com.zll.onlineExam.dao.ArticleDao;
import com.zll.onlineExam.dao.BaseDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class ArticleDaoImpl extends BaseDao implements ArticleDao {
    @Override
    public void addArticle(Map in) {
        int i = sqlTemplate.insert("ArticleDaoImpl.addArticle",in);
        if (i<1){
            throw new MyDaoException("插入文章记录失败");
        }
    }

    @Override
    public void updateArticle(Map in) {
        int i = sqlTemplate.update("ArticleDaoImpl.updateArticle",in);
        if (i<1){
            throw new MyDaoException("更新文章记录失败");
        }
    }

    @Override
    public List<Map> listArticles(Map in) {
        List<Map> list = sqlTemplate.selectList("ArticleDaoImpl.listArticles",in);
        return list;
    }

    @Override
    public int listArticlesCount(Map in) {
        List<Map> list = sqlTemplate.selectList("ArticleDaoImpl.listArticlesCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }

    @Override
    public List<Map> listUserReadArticles(Map in) {
        List<Map> list = sqlTemplate.selectList("ArticleDaoImpl.listUserReadArticles",in);
        return list;
    }

    @Override
    public int listUserReadArticlesCount(Map in) {
        List<Map> list = sqlTemplate.selectList("ArticleDaoImpl.listUserReadArticlesCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }

    @Override
    public void addUserReadArticle(Map in) {
        int i = sqlTemplate.insert("ArticleDaoImpl.addUserReadArticle",in);
        if (i<1){
            throw new MyDaoException("插入文章记录失败");
        }
    }

    @Override
    public void updateUserReadArticle(Map in) {
        int i = sqlTemplate.update("ArticleDaoImpl.updateUserReadArticle",in);
        if (i<1){
            throw new MyDaoException("更新文章记录失败");
        }
    }
}
