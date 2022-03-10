package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.UserQuestionAnswerDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("用户答案表OUT")
public class UserQuestionAnswerDtoOut extends UserQuestionAnswerDto {
}
