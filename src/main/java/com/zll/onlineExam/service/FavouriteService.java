package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.in.FavouriteDtoIn;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.dto.PageDto;

import java.util.List;

public interface FavouriteService {
    Resp<Void> addFavourite(FavouriteDtoIn in);
    Resp<Void> updateFavourite(FavouriteDtoIn in);
    Resp<Void> deleteFavourite(FavouriteDtoIn in);
    Resp<List<? extends PageDto>> listFavourites(FavouriteDtoIn in);
}
