package com.zyw.zhuangdian.pojo.dto;

import com.zyw.zhuangdian.constant.ServiceConstant;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户信息")
public class FileDto extends PageDto{
    @ApiModelProperty("主键id")
    private Long id;
    @ApiModelProperty("文件MD5 40")
    private String fileMd5;
    @ApiModelProperty("保存的文件名 40")
    private String fileName;
    @ApiModelProperty("保存的文件扩展名 10")
    private String fileType;
    @ApiModelProperty("记录状态 0 正常 1 失效")
    private int status = ServiceConstant.STATUS_VALID;
    @ApiModelProperty("创建时间")
    private Date createTime;

}
