package com.zyw.zhuangdian.controller;

import com.alibaba.fastjson.JSONObject;
import com.zyw.zhuangdian.enums.MsgCode;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.in.UserDtoIn;
import com.zyw.zhuangdian.pojo.out.UserDtoOut;
import com.zyw.zhuangdian.property.MyProperties;
import com.zyw.zhuangdian.service.UserService;
import com.zyw.zhuangdian.util.Assert;
import com.zyw.zhuangdian.util.BeanConvertUtil;
import com.zyw.zhuangdian.util.JWTUtil;
import com.zyw.zhuangdian.util.RespUtil;
import org.mindrot.jbcrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;


@RestController
@RequestMapping(value = "/user")
public class UserController {
    private final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private MyProperties properties;

    @RequestMapping(value = "/listUsers",method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listUsers(@RequestBody JSONObject json){
        UserDtoIn in = BeanConvertUtil.covertBean(json, UserDtoIn.class);
        Resp<List<UserDtoOut>> resp = userService.listUsers(in);
        return RespUtil.OK(resp);
    }

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> register(@RequestBody JSONObject json) {

        Assert.hasKeyAndValue(json, "username", "用户名不能为空");
        Assert.hasKeyAndValue(json, "password", "密码不能为空");

        UserDtoIn in = BeanConvertUtil.covertBean(json, UserDtoIn.class);
         userService.addUser(in);

        in.harmless();
        Resp<List<UserDtoOut>> userBack = userService.listUsers(in);

        Resp<UserDtoOut> out = new Resp<>();
        out.setData(userBack.getData().get(0));

        return RespUtil.OK(out);
    }

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> login(@RequestBody JSONObject json) {

        Assert.hasKeyAndValue(json, "username", "用户名不能为空");
        Assert.hasKeyAndValue(json, "password", "密码不能为空");

        UserDtoIn in = BeanConvertUtil.covertBean(json, UserDtoIn.class);
        String password = in.getPassword();
        in.setPassword("");

        // 查不到用户
        Resp<List<UserDtoOut>> resp = userService.listUsers(in);
        if (resp.getTotal() != 1) {
            return RespUtil.SYSTEM_ERROR(MsgCode.MSG_USER_NOT_EXIST);
        }

        UserDtoOut out = resp.getData().get(0);
        if (BCrypt.hashpw(password, out.getSalt()).equals(out.getPassword())) {
            String token = "";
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
            userService.updateUser(in);
            out.harmless();
            Resp<UserDtoOut> res = new Resp<>();
            res.setData(out);
            return RespUtil.OK(res);

        } else {
            return RespUtil.SYSTEM_ERROR(MsgCode.MSG_WRONG_LOGIN);
        }
    }

    @RequestMapping(value = "/flush", method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> flush(HttpServletRequest request, @RequestBody JSONObject json) {
        String token = request.getHeader(JWTUtil.AUTH_HEADER_KEY);
        token = token.replace(properties.getToken_prefix(), "");

        UserDtoIn in = new UserDtoIn();
        in.setToken(token);
        if (json.containsKey("remember") && json.getBoolean("remember")!= null){
            in.setRemember(json.getBooleanValue("remember"));
        }
        Resp<UserDtoOut> res = userService.checkToken(in, true);
        return RespUtil.OK(res);
    }


}