package com.zyw.zhuangdian.pojo.dto;

import com.zyw.zhuangdian.constant.ServiceConstant;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("试卷表")
public class PaperDto extends PageDto{

    @ApiModelProperty("主键id")
    private Long pid;
    @ApiModelProperty("试卷标题")
    private String title;
    @ApiModelProperty("试卷简介")
    private String summary;
    @ApiModelProperty("试卷类型 limited unlimited")
    private String type;
    @ApiModelProperty("测试时长 分钟")
    private String duration;
    @ApiModelProperty("过期时间")
    private String expireTime;
    @ApiModelProperty("试卷标签")
    private String tag;
    @ApiModelProperty("记录状态 0 失效 1 有效")
    private int status = ServiceConstant.STATUS_VALID;
    @ApiModelProperty("创建时间")
    private Date createTime;
}
