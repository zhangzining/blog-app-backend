package com.zyw.zhuangdian;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;


@EnableTransactionManagement
@SpringBootApplication
public class ZhuangdianApplication {
    public static void main(String[] args) {
        SpringApplication.run(ZhuangdianApplication.class, args);
    }

}
