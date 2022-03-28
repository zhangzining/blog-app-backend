package com.zll.onlineExam.dao.impl;

import com.zll.onlineExam.dao.MenuDao;
import com.zll.onlineExam.dao.BaseDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class MenuDaoImpl extends BaseDao implements MenuDao {
    @Override
    public void addMenu(Map in) {
        int i = sqlTemplate.insert("MenuDaoImpl.addMenu",in);
        if (i<1){
            throw new MyDaoException("插入菜单记录失败");
        }
    }

    @Override
    public void updateMenu(Map in) {
        int i = sqlTemplate.update("MenuDaoImpl.updateMenu",in);
        if (i<1){
            throw new MyDaoException("更新菜单记录失败");
        }
    }

    @Override
    public List<Map> listMenus(Map in) {
        List<Map> list = sqlTemplate.selectList("MenuDaoImpl.listMenus",in);
        return list;
    }

    @Override
    public int listMenusCount(Map in) {
        List<Map> list = sqlTemplate.selectList("MenuDaoImpl.listMenusCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}
