package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.UserQuestionAnswerDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("用户答案表IN")
public class UserQuestionAnswerDtoIn extends UserQuestionAnswerDto {
}
