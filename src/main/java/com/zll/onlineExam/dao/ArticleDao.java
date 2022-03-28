package com.zll.onlineExam.dao;

import java.util.List;
import java.util.Map;

public interface ArticleDao {
    void addArticle(Map in);
    void updateArticle(Map in);
    List<Map> listArticles(Map in);
    int listArticlesCount(Map in);
    List<Map> listUserReadArticles(Map in);
    int listUserReadArticlesCount(Map in);
    void addUserReadArticle(Map in);
    void updateUserReadArticle(Map in);
}
