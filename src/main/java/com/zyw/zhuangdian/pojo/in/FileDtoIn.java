package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.FileDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户信息IN")
public class FileDtoIn extends FileDto {
    @ApiModelProperty("以base64编码的文件")
    private String base64File;
    @ApiModelProperty("以base64编码的文件s")
    private List<String> base64Files;
    @ApiModelProperty("要删除的文件ids")
    private List<Integer> fileIds;
}
