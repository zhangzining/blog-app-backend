package com.zll.onlineExam.controller;

import com.alibaba.fastjson.JSONObject;
import com.zll.onlineExam.pojo.dto.UserDto;
import com.zll.onlineExam.pojo.in.UserDtoIn;
import com.zll.onlineExam.pojo.out.UserDtoOut;
import com.zll.onlineExam.property.MyProperties;
import com.zll.onlineExam.service.CacheService;
import com.zll.onlineExam.service.UserService;
import com.zll.onlineExam.util.Assert;
import com.zll.onlineExam.util.BeanConvertUtil;
import com.zll.onlineExam.util.RespUtil;
import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.pojo.Resp;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/admin")
@RequiredArgsConstructor
@Slf4j
public class AdminController {
    private final UserService userService;
    private final CacheService cacheService;
    private final MyProperties properties;

    /**
     * 列出普通用户
     * @param json
     * @return
     */
    @RequestMapping(value = "/listUsers", method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listUsers(@RequestBody JSONObject json) {
        UserDtoIn in = BeanConvertUtil.covertBean(json, UserDtoIn.class);
        in.setPrivilege(ServiceConstant.PRIVILEGE_NORMAL);
        Resp<List<UserDtoOut>> resp = userService.listUsers(in);
        if (resp.getTotal()>0){
            resp.getData().forEach(UserDto::harmless);
        }
        return RespUtil.OK(resp);
    }

    /**
     * 列出管理员
     * @param json
     * @return
     */
    @RequestMapping(value = "/listAdministrators", method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> listAdministrators(@RequestBody JSONObject json) {
        UserDtoIn in = BeanConvertUtil.covertBean(json, UserDtoIn.class);
        in.setPrivilege(ServiceConstant.PRIVILEGE_ADMINISTRATOR);
        Resp<List<UserDtoOut>> resp = userService.listUsers(in);
        if (resp.getTotal()>0){
            resp.getData().forEach(UserDto::harmless);
        }
        return RespUtil.OK(resp);
    }

    /**
     * 重置用户密码
     * @param json
     * @return
     */
    @RequestMapping(value = "/resetUserPassword", method = RequestMethod.POST)
    public ResponseEntity<Resp<?>> resetUserPassword(@RequestBody JSONObject json) {
        Assert.hasKey(json,"uid","用户id不能为空");

        UserDtoIn in = BeanConvertUtil.covertBean(json, UserDtoIn.class);
        in.setPassword("123456");
        Resp<Void> resp = userService.updateUser(in);
        return RespUtil.OK(resp);
    }


}
