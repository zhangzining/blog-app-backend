package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.UserQuestionAnswerDto;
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
