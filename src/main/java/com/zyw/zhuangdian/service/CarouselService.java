package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.CarouselDtoIn;
import com.zyw.zhuangdian.pojo.out.CarouselDtoOut;

import java.util.List;

public interface CarouselService {
    Resp<Void> addCarousel(CarouselDtoIn in);
    Resp<Void> updateCarousel(CarouselDtoIn in);
    Resp<Void> deleteCarousel(CarouselDtoIn in);
    Resp<List<CarouselDtoOut>> listCarousels(CarouselDtoIn in);
}