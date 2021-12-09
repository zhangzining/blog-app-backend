package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.dao.ArticleDao;
import com.zyw.zhuangdian.dao.ProductionDao;
import com.zyw.zhuangdian.pojo.in.ContentDtoIn;
import com.zyw.zhuangdian.pojo.out.ContentDtoOut;
import com.zyw.zhuangdian.service.ContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContentServiceImpl implements ContentService {

    @Autowired
    private ProductionDao productionDao;
    @Autowired
    private ArticleDao articleDao;

    @Override
    public List<ContentDtoOut> searchContents(ContentDtoIn in) {
        return null;
    }

    @Override
    public List<ContentDtoOut> recommendContents(ContentDtoIn in) {
        return null;
    }
}
