package com.zyw.zhuangdian.dao.impl;

import com.zyw.zhuangdian.dao.BaseDao;
import com.zyw.zhuangdian.dao.SubscribeDao;
import com.zyw.zhuangdian.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class SubscribeDaoImpl extends BaseDao implements SubscribeDao {
    @Override
    public void addSubscribe(Map in) {
        int i = sqlTemplate.insert("SubscribeDaoImpl.addSubscribe",in);
        if (i<1){
            throw new MyDaoException("插入关注记录失败");
        }
    }

    @Override
    public void updateSubscribe(Map in) {
        int i = sqlTemplate.update("SubscribeDaoImpl.updateSubscribe",in);
        if (i<1){
            throw new MyDaoException("更新关注记录失败");
        }
    }

    @Override
    public void deleteSubscribe(Map in) {
        int i = sqlTemplate.update("SubscribeDaoImpl.deleteSubscribe",in);
        if (i!=1){
            throw new MyDaoException("删除关注记录失败");
        }
    }

    @Override
    public List<Map> listSubscribes(Map in) {
        List<Map> list = sqlTemplate.selectList("SubscribeDaoImpl.listSubscribes",in);
        return list;
    }

    @Override
    public List<Map> listSubscribers(Map in) {
        List<Map> list = sqlTemplate.selectList("SubscribeDaoImpl.listSubscribers",in);
        return list;
    }

    @Override
    public int listSubscribesCount(Map in) {
        List<Map> list = sqlTemplate.selectList("SubscribeDaoImpl.listSubscribesCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}
