package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.MessageDto;
import io.swagger.annotations.ApiModel;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
//@NoArgsConstructor
@ApiModel("消息表OUT")
@ToString(callSuper = true)
public class MessageDtoOut extends MessageDto {
}
