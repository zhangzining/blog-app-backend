package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.SubscribeDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("关注OUT")
@ToString(callSuper = true)
public class SubscribeDtoOut extends SubscribeDto {
}
