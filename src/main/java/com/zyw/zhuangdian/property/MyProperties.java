package com.zyw.zhuangdian.property;


import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@Component
@ConfigurationProperties(prefix = "zhuangdian",ignoreUnknownFields = false)
public class MyProperties {

    // 一天 ms
    private int jwt_exp_time = 60*60*24*1000;

    private String token_prefix = "zhuangdian ";

    private String upload_file_location = "uploads";
}
