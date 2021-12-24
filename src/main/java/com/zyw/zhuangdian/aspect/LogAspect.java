package com.zyw.zhuangdian.aspect;

import com.zyw.zhuangdian.enums.MsgCode;
import com.zyw.zhuangdian.interceptor.JWTInterceptor;
import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.HistoryDto;
import com.zyw.zhuangdian.pojo.in.UserDtoIn;
import com.zyw.zhuangdian.pojo.out.UserDtoOut;
import com.zyw.zhuangdian.property.MyProperties;
import com.zyw.zhuangdian.service.CacheService;
import com.zyw.zhuangdian.service.HistoryService;
import com.zyw.zhuangdian.service.UserService;
import com.zyw.zhuangdian.util.JWTUtil;
import com.zyw.zhuangdian.util.RespUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Order(-1)
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class LogAspect {

    private final UserService userService;

    private final HistoryService historyService;

    private final MyProperties properties;


    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
    public void restController(){}

    @Pointcut("@annotation(com.zyw.zhuangdian.annotation.SysLog)")
    public void sysLog(){}

    @Around("restController()")
    public Object requestLog(ProceedingJoinPoint point) throws Throwable {
        HistoryDto history = new HistoryDto();
        ResponseEntity<Resp<?>> out = RespUtil.SYSTEM_ERROR(MsgCode.MSG_ERROR);
        // 取得请求对象
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        List<String> list = Arrays.stream(point.getArgs()).map(Object::toString).collect(Collectors.toList());

        log.info("==== 请求入参 ====:{}",String.join("|",list));

        try{
            history.setRequestContent(String.join("|",list));
            history.setApi(request.getRequestURI());
            history.setIp(JWTInterceptor.getIpAddress(request));
            // 获取uid
            String token = request.getHeader(JWTUtil.AUTH_HEADER_KEY).replace(properties.getTokenPrefix(), "");
            String uid = JWTUtil.getUserId(token);
            history.setUid(uid);
            // 获取用户
            UserDtoIn in = new UserDtoIn();
            String nickname = "查无此人";
            in.setUid(uid);
            in.setPrivilege(null);
            Resp<List<UserDtoOut>> resp = userService.listUsers(in);
            if (resp.getTotal() == 1) {
                nickname = resp.getData().get(0).getNickname();
            }

            history.setNickname(nickname);
            out = (ResponseEntity<Resp<?>>) point.proceed();
            log.info("==== 请求出参 ====:{}",out);
            history.setResponseHttpCode(out.getStatusCode().toString());
            history.setResponseContent(String.valueOf(out.getBody()));
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            log.info(history.toString());
//            historyService.addHistory(history);
        }

        return out;
    }
}
