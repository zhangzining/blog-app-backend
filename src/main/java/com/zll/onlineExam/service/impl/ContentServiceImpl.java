package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.dao.ArticleDao;
import com.zll.onlineExam.dao.ProductionDao;
import com.zll.onlineExam.pojo.in.ContentDtoIn;
import com.zll.onlineExam.pojo.out.ContentDtoOut;
import com.zll.onlineExam.service.ContentService;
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
