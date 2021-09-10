package com.zyw.zhuangdian.dao;

import java.util.List;
import java.util.Map;

public interface ArticleDao {
    void addArticle(Map in);
    void updateArticle(Map in);
    List<Map> listArticles(Map in);
    int listArticlesCount(Map in);
}
