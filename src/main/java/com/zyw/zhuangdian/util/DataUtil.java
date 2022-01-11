package com.zyw.zhuangdian.util;

public class DataUtil {
    public static String genVerifyCode(){
        return String.valueOf(Math.random() * 414141 + 495721).substring(0, 6);
    }
}
