package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.constant.ServiceConstant;
import com.zyw.zhuangdian.dao.UserDao;
import com.zyw.zhuangdian.enums.MsgCode;
import com.zyw.zhuangdian.exceptions.TokenInvalidException;
import com.zyw.zhuangdian.property.MyProperties;
import com.zyw.zhuangdian.service.UserService;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.UserDtoIn;
import com.zyw.zhuangdian.pojo.out.UserDtoOut;
import com.zyw.zhuangdian.util.Base64Util;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import com.zyw.zhuangdian.util.JWTUtil;
import org.apache.commons.lang3.StringUtils;
import org.mindrot.jbcrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    private final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserDao userDao;

    @Autowired
    private MyProperties properties;

    @Override
    public Resp<Void> addUser(UserDtoIn in) {
        Resp<Void> resp = new Resp<>();

        in.setUid(Base64Util.newUUID());
        in.setSalt(BCrypt.gensalt());
        in.setPassword(BCrypt.hashpw(in.getPassword(),in.getSalt()));

        userDao.addUser(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateUser(UserDtoIn in) {
        Resp<Void> resp = new Resp<>();

        userDao.updateUser(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteUser(UserDtoIn in) {
        Resp<Void> resp = new Resp<>();

        in.setStatus(ServiceConstant.STATUS_INVALID);

        userDao.updateUser(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<UserDtoOut>> listUsers(UserDtoIn in) {
        Resp<List<UserDtoOut>> resp = new Resp<>();

        int count = userDao.listUsersCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> users = userDao.listUsers(BeanConvertUtil.beanCovertMap(in));
            resp.setData(BeanConvertUtil.covertBeanList(users, UserDtoOut.class));
        }

        resp.setTotal(count);
        resp.setRecords((int) Math.ceil((double)count / (double)in.getRow()));
        resp.setPage(in.getPage());
        resp.setRow(in.getRow());

        return resp;
    }

    @Override
    public Resp<UserDtoOut> checkToken(UserDtoIn in, boolean flush) {

        Resp<List<UserDtoOut>> resp = listUsers(in);
        if (resp.getTotal() != 1 || StringUtils.isBlank(in.getToken())) {
            throw new TokenInvalidException(MsgCode.MSG_UN_AUTH);
        }

        UserDtoOut out = resp.getData().get(0);
        String token = in.getToken();

        if (JWTUtil.verify(token, out.getUid(), out.getSalt()) && !JWTUtil.isExpiration(token)) {
            if (flush) {
                // 刷新 token
                if (!in.isRemember()) {
                    token = JWTUtil.sign(
                            out.getUid(), out.getSalt(),
                            new Date(System.currentTimeMillis() + properties.getJwt_exp_time()));
                    logger.info("exp_time: 一天");
                } else {
                    token = JWTUtil.sign(
                            out.getUid(), out.getSalt(),
                            new Date(System.currentTimeMillis() + 7L * properties.getJwt_exp_time()));
                    logger.info("exp_time: 七天");
                }
                out.setToken(token);
                in.setToken(token);
                in.setId(out.getId());
                updateUser(in);
            }
            out.harmless();
            Resp<UserDtoOut> res = new Resp<>();
            res.setData(out);
            return res;
        } else {
            throw new TokenInvalidException(MsgCode.MSG_WRONG_LOGIN);
        }
    }


}
