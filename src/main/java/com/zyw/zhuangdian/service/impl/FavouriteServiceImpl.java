package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.dao.FavouriteDao;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.PageDto;
import com.zyw.zhuangdian.pojo.in.FavouriteDtoIn;
import com.zyw.zhuangdian.pojo.out.FavouriteDtoOut;
import com.zyw.zhuangdian.property.MyProperties;
import com.zyw.zhuangdian.service.FavouriteService;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class FavouriteServiceImpl implements FavouriteService {
    private final Logger logger = LoggerFactory.getLogger(FavouriteServiceImpl.class);

    @Autowired
    private FavouriteDao FavouriteDao;

    @Autowired
    private MyProperties properties;

    @Override
    public Resp<Void> addFavourite(FavouriteDtoIn in) {
        Resp<Void> resp = new Resp<>();

        FavouriteDao.addFavourite(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateFavourite(FavouriteDtoIn in) {
        Resp<Void> resp = new Resp<>();

        FavouriteDao.updateFavourite(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteFavourite(FavouriteDtoIn in) {
        Resp<Void> resp = new Resp<>();
        FavouriteDao.deleteFavourite(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<FavouriteDtoOut>> listFavourites(FavouriteDtoIn in) {
        Resp<List<FavouriteDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }
        // 手动装配
        int count = FavouriteDao.listFavouritesCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> articles = FavouriteDao.listFavourites(BeanConvertUtil.beanCovertMap(in));
            List<FavouriteDtoOut> dtoOuts = new ArrayList<>();
//
            resp.setData(dtoOuts);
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
