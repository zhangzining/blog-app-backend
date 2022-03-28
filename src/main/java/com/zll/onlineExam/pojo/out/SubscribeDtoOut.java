package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.SubscribeDto;
import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("关注OUT")
@ToString(callSuper = true)
public class SubscribeDtoOut extends SubscribeDto {
}
