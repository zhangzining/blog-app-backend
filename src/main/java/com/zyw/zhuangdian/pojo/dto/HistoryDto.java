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
@ApiModel("操作记录表")
public class HistoryDto extends PageDto{
    @ApiModelProperty("主键id")
    private Long hid;
    @ApiModelProperty("操作者ID 32")
    private String uid;
    @ApiModelProperty("访问ip 30")
    private String ip;
    @ApiModelProperty("访问接口")
    private String api;
    @ApiModelProperty("消息内容")
    private String action;
    @ApiModelProperty("token验证 0 失败 1 有效")
    private int access = ServiceConstant.STATUS_VALID;
    @ApiModelProperty("记录状态 0 失效 1 有效")
    private int status = ServiceConstant.STATUS_VALID;
    @ApiModelProperty("创建时间")
    private Date createTime;
}
