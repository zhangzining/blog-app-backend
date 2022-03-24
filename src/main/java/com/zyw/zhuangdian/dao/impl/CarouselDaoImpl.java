package com.zyw.zhuangdian.dao.impl;

import com.zyw.zhuangdian.dao.BaseDao;
import com.zyw.zhuangdian.dao.CarouselDao;
import com.zyw.zhuangdian.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class CarouselDaoImpl extends BaseDao implements CarouselDao {
    @Override
    public void addCarousel(Map in) {
        int i = sqlTemplate.insert("CarouselDaoImpl.addCarousel",in);
        if (i<1){
            throw new MyDaoException("插入轮播记录失败");
        }
    }

    @Override
    public void updateCarousel(Map in) {
        int i = sqlTemplate.update("CarouselDaoImpl.updateCarousel",in);
        if (i<1){
            throw new MyDaoException("更新轮播记录失败");
        }
    }

    @Override
    public List<Map> listCarousel(Map in) {
        List<Map> list = sqlTemplate.selectList("CarouselDaoImpl.listCarousels",in);
        return list;
    }

    @Override
    public int listCarouselsCount(Map in) {
        List<Map> list = sqlTemplate.selectList("CarouselDaoImpl.listCarouselsCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}