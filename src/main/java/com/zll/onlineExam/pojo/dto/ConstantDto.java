package com.zll.onlineExam.pojo.dto;

import com.zll.onlineExam.constant.ServiceConstant;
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
@ApiModel("常量信息")
public class ConstantDto extends PageDto{
    @ApiModelProperty("主键id")
    private Long cid;
    @ApiModelProperty("类目 40")
    private String key;
    @ApiModelProperty("类目注释 40")
    private String keyName;
    @ApiModelProperty("值 40")
    private String value;
    @ApiModelProperty("值注释 40")
    private String valueName;
    @ApiModelProperty("记录状态 0 失效 1 有效")
    private int status = ServiceConstant.STATUS_VALID;
    @ApiModelProperty("创建时间")
    private Date createTime;

}
