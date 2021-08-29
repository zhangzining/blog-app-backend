package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.FileDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户信息IN")
public class FileDtoIn extends FileDto {
    private String base64File;
}
