package com.zyw.zhuangdian.pojo.dto;


import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = false)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户信息")
public class FileDto {
    private String base64File;
    private String fileName;
    private String fileType;
}
