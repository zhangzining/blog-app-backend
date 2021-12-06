package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.SubscribeDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("关注OUT")
public class SubscribeDtoOut extends SubscribeDto {
}
