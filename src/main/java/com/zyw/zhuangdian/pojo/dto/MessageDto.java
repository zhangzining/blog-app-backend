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
@ApiModel("消息表")
public class MessageDto extends PageDto{
    @ApiModelProperty("主键id")
    private Long mid;
    @ApiModelProperty("发送者ID 32")
    private String fromUid;
    @ApiModelProperty("接受者ID 32")
    private String toUid;
    @ApiModelProperty("消息内容")
    private String content;
    @ApiModelProperty("记录状态 0 失效 1 未读 2 已读")
    private int status = ServiceConstant.MESSAGE_UNREAD;
    @ApiModelProperty("创建时间")
    private Date createTime;

}
