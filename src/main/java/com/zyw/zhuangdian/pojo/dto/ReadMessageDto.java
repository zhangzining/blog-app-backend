package com.zyw.zhuangdian.pojo.dto;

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
public class ReadMessageDto extends PageDto{
    @ApiModelProperty("主键id")
    private Long rid;
    @ApiModelProperty("消息表主键id")
    private Long mid;
    @ApiModelProperty("发送者ID 32")
    private String fromUid;
    @ApiModelProperty("接受者ID 32")
    private String toUid;
    @ApiModelProperty("创建时间/已读时间")
    private Date createTime;
}
