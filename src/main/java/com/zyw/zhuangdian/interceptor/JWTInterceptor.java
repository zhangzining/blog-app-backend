package com.zyw.zhuangdian.interceptor;

import com.zyw.zhuangdian.exceptions.TokenInvalidException;
import com.zyw.zhuangdian.pojo.in.UserDtoIn;
import com.zyw.zhuangdian.property.MyProperties;
import com.zyw.zhuangdian.service.CacheService;
import com.zyw.zhuangdian.service.UserService;
import com.zyw.zhuangdian.util.JWTUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class JWTInterceptor extends HandlerInterceptorAdapter {

    @Autowired
    private CacheService cacheService;

    @Autowired
    private MyProperties properties;


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {


        //放行options请求
        if (HttpMethod.OPTIONS.toString().equals(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return true;
        }

        // 获取请求头信息authorization信息
        final String authHeader = request.getHeader(JWTUtil.AUTH_HEADER_KEY);

        if (StringUtils.isNoneEmpty(authHeader) && StringUtils.startsWith(authHeader, properties.getTokenPrefix())) {
            String token = authHeader.replace(properties.getTokenPrefix(), "");
            String uid = JWTUtil.getUserId(token);
            String key = properties.getCacheTokenPrefix() + uid;
            if (cacheService.hasKey(key)) {
                return true;
            } else {
                request.getRequestDispatcher("/error?error=401").forward(request, response);
                return false;
            }
        } else {
            request.getRequestDispatcher("/error?error=401").forward(request, response);
            return false;
        }
    }
}
