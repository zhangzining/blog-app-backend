package com.zyw.zhuangdian.interceptor;

import com.zyw.zhuangdian.property.MyProperties;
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
    private MyProperties properties;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

//        System.out.println("================="+request.getMethod());

        //放行options请求
        if (HttpMethod.OPTIONS.toString().equals(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return true;
        }

        // 获取请求头信息authorization信息
        final String authHeader = request.getHeader(JWTUtil.AUTH_HEADER_KEY);

        if (StringUtils.isEmpty(authHeader) || !StringUtils.startsWith(authHeader, properties.getToken_prefix())) {
            String contextPath = request.getContextPath();
            response.sendRedirect(contextPath+"/api/error?error=401");
            return false;
        }else{
            return true;
        }


        //只检查是否带token，不做合法性检查


    }
}
