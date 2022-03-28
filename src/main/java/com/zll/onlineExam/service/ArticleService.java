package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.ArticleDtoIn;
import com.zll.onlineExam.pojo.out.ArticleDtoOut;

import java.util.List;

public interface ArticleService {
    Resp<Void> addArticle(ArticleDtoIn in);
    Resp<Void> updateArticle(ArticleDtoIn in);
    Resp<Void> deleteArticle(ArticleDtoIn in);
    Resp<List<ArticleDtoOut>> listArticles(ArticleDtoIn in);
    Resp<Void> userReadArticle(ArticleDtoIn in);
    Resp<List<ArticleDtoOut>> listUserReadArticles(ArticleDtoIn in);
}
