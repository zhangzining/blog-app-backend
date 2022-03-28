package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.dto.MenuDto;
import com.zll.onlineExam.pojo.in.MenuDtoIn;
import com.zll.onlineExam.pojo.out.MenuDtoOut;
import com.zll.onlineExam.pojo.Resp;

import java.util.List;

public interface MenuService {
    Resp<Void> addMenu(MenuDtoIn in);
    Resp<Void> updateMenu(MenuDtoIn in);
    Resp<Void> deleteMenu(MenuDtoIn in);
    Resp<List<MenuDtoOut>> showMenus(MenuDtoIn in);
    Resp<List<MenuDto>> listMenus(MenuDtoIn in);
}
