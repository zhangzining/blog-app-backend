package com.zyw.zhuangdian.dao;

import java.util.List;
import java.util.Map;

public interface CarouselDao {
    void addCarousel(Map in);
    void updateCarousel(Map in);
    List<Map> listCarousel(Map in);
    int listCarouselsCount(Map in);
}