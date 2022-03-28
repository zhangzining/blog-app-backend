package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.MessageDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
//@NoArgsConstructor
@ApiModel("消息表OUT")
@ToString(callSuper = true)
public class MessageDtoOut extends MessageDto {
    @ApiModelProperty("发送者昵称")
    private String fromName;
    @ApiModelProperty("接收者昵称")
    private String toName;
    @ApiModelProperty("已读状态")
    private Integer readStatus;
}
