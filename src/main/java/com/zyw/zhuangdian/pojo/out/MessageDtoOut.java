package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.MessageDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
//@NoArgsConstructor
@ApiModel("消息表OUT")
public class MessageDtoOut extends MessageDto {
}
