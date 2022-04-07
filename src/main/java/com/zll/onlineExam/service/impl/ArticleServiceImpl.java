package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.dao.ArticleDao;
import com.zll.onlineExam.dao.UserDao;
import com.zll.onlineExam.enums.MsgCode;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.in.ArticleDtoIn;
import com.zll.onlineExam.pojo.in.UserDtoIn;
import com.zll.onlineExam.pojo.out.ArticleDtoOut;
import com.zll.onlineExam.pojo.out.UserDtoOut;
import com.zll.onlineExam.property.MyProperties;
import com.zll.onlineExam.util.BeanConvertUtil;
import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.service.ArticleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceImpl implements ArticleService {
    private final Logger logger = LoggerFactory.getLogger(ArticleServiceImpl.class);

    @Autowired
    private ArticleDao articleDao;
    @Autowired
    private UserDao userDao;

    @Autowired
    private MyProperties properties;

    @Override
    public Resp<Void> addArticle(ArticleDtoIn in) {
        Resp<Void> resp = new Resp<>();

        articleDao.addArticle(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateArticle(ArticleDtoIn in) {
        Resp<Void> resp = new Resp<>();

        articleDao.updateArticle(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteArticle(ArticleDtoIn in) {
        Resp<Void> resp = new Resp<>();

        in.setStatus(ServiceConstant.STATUS_INVALID);

        articleDao.updateArticle(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<ArticleDtoOut>> listArticles(ArticleDtoIn in) {
        Resp<List<ArticleDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = articleDao.listArticlesCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = articleDao.listArticles(BeanConvertUtil.beanCovertMap(in));
            List<ArticleDtoOut> dtoOuts = new ArrayList<>();
            for (Map m: articles){
                ArticleDtoOut o = BeanConvertUtil.covertBean(m,ArticleDtoOut.class);
                o.setPublisherUser(BeanConvertUtil.covertBean(m, UserDtoOut.class));
                o.getPublisherUser().harmless();
                dtoOuts.add(o);
            }
            resp.setData(dtoOuts);
        }else{
            resp.setData(new ArrayList<>());
        }

        resp.setTotal(count);
        if (in.getPage() != PageDto.DEFAULT_PAGE) {
            resp.setRecords((int) Math.ceil((double) count / (double) in.getRow()));
            resp.setPage(in.getPage());
            resp.setRow(in.getRow());
        }
        return resp;
    }

    @Override
    public Resp<Void> userReadArticle(ArticleDtoIn in) {
        Resp<Void> resp = new Resp<>();
        int count = articleDao.listUserReadArticlesCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 1){
            throw new IllegalArgumentException("重复的记录");
        }
        if (count == 1){
            List<Map> articles = articleDao.listUserReadArticles(BeanConvertUtil.beanCovertMap(in));
            List<ArticleDtoOut> readArticles = BeanConvertUtil.covertBeanList(articles,ArticleDtoOut.class);
            // 如果原记录没有积分且
            if (readArticles.get(0).getGainBonusScore() == 0 && in.getGainBonusScore() != 0){
                // 增加用户积分
                UserDtoIn userDtoIn = new UserDtoIn();
                userDtoIn.setUid(in.getUid());
                int userCount = userDao.listUsersCount(BeanConvertUtil.beanCovertMap(in));
                if(userCount > 0){
                    List<UserDtoOut> userDtoOuts = BeanConvertUtil.covertBeanList(userDao.listUsers(BeanConvertUtil.beanCovertMap(userDtoIn)),UserDtoOut.class);
                    UserDtoOut user = userDtoOuts.get(0);
                    user.setScore(String.valueOf(Integer.parseInt(user.getScore())+in.getGainBonusScore()));
                    user.setTotalScore(String.valueOf(Integer.parseInt(user.getTotalScore())+in.getGainBonusScore()));
                    userDao.updateUser(BeanConvertUtil.beanCovertMap(user));
                }else{
                    return new Resp<>(MsgCode.MSG_USER_NOT_EXIST);
                }
                // 修改阅读记录
                articleDao.updateUserReadArticle(BeanConvertUtil.beanCovertMap(in));
            }
        }
        if (count == 0){
            articleDao.addUserReadArticle(BeanConvertUtil.beanCovertMap(in));
        }
        return resp;
    }

    @Override
    public Resp<List<ArticleDtoOut>> listUserReadArticles(ArticleDtoIn in) {
        Resp<List<ArticleDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        int count = articleDao.listUserReadArticlesCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = articleDao.listUserReadArticles(BeanConvertUtil.beanCovertMap(in));
            List<ArticleDtoOut> dtoOuts = new ArrayList<>();
            for (Map m: articles){
                ArticleDtoOut o = BeanConvertUtil.covertBean(m,ArticleDtoOut.class);
                o.setPublisherUser(BeanConvertUtil.covertBean(m,UserDtoOut.class));
                o.getPublisherUser().harmless();
                dtoOuts.add(o);
            }
            resp.setData(dtoOuts);
        }else{
            resp.setData(new ArrayList<>());
        }

        resp.setTotal(count);
        if (in.getPage() != PageDto.DEFAULT_PAGE) {
            resp.setRecords((int) Math.ceil((double) count / (double) in.getRow()));
            resp.setPage(in.getPage());
            resp.setRow(in.getRow());
        }
        return resp;
    }
}
