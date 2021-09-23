package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.MenuDto;
import com.zyw.zhuangdian.pojo.in.MenuDtoIn;
import com.zyw.zhuangdian.pojo.out.MenuDtoOut;

import java.util.List;

public interface MenuService {
    Resp<Void> addMenu(MenuDtoIn in);
    Resp<Void> updateMenu(MenuDtoIn in);
    Resp<Void> deleteMenu(MenuDtoIn in);
    Resp<List<MenuDtoOut>> showMenus(MenuDtoIn in);
    Resp<List<MenuDto>> listMenus(MenuDtoIn in);
}
