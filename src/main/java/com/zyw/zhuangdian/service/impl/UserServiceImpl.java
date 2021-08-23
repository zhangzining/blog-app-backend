package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.constant.ServiceConstant;
import com.zyw.zhuangdian.dao.UserDao;
import com.zyw.zhuangdian.service.UserService;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.UserIn;
import com.zyw.zhuangdian.pojo.out.UserOut;
import com.zyw.zhuangdian.util.Base64Util;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public Resp<Void> addUser(UserIn in) {
        Resp<Void> resp = new Resp<>();

        in.setUid(Base64Util.newUUID());
        in.setSalt(BCrypt.gensalt());
        in.setPassword(BCrypt.hashpw(in.getPassword(),in.getSalt()));

        userDao.addUser(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateUser(UserIn in) {
        Resp<Void> resp = new Resp<>();

        userDao.updateUser(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteUser(UserIn in) {
        Resp<Void> resp = new Resp<>();

        in.setStatus(ServiceConstant.STATUS_INVALID);

        userDao.updateUser(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<UserOut>> listUsers(UserIn in) {
        Resp<List<UserOut>> resp = new Resp<>();

        int count = userDao.listUsersCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> users = userDao.listUsers(BeanConvertUtil.beanCovertMap(in));
            resp.setData(BeanConvertUtil.covertBeanList(users,UserOut.class));
        }

        resp.setTotal(count);
        resp.setRecords((int) Math.ceil((double)count / (double)in.getRow()));
        resp.setPage(in.getPage());
        resp.setRow(in.getRow());

        return resp;
    }


}
