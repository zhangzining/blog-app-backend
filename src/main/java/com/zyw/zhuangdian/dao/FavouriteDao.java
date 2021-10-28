package com.zyw.zhuangdian.dao;

import java.util.List;
import java.util.Map;

public interface FavouriteDao {
    void addFavourite(Map in);
    void updateFavourite(Map in);
    void deleteFavourite(Map in);
    List<Map> listFavourites(Map in);
    int listFavouritesCount(Map in);
    
}
