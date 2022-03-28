package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.SubscribeDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("关注IN")
public class SubscribeDtoIn extends SubscribeDto {
}
