package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.MessageDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("消息表IN")
@ToString(callSuper = true)
public class MessageDtoIn extends MessageDto {

    @ApiModelProperty("消息记录主键数组")
    private List<Long> midList;
    @ApiModelProperty("接收者ID")
    private String receiverUid;
    @ApiModelProperty("另一个可选状态")
    private String sideStatus;

}
