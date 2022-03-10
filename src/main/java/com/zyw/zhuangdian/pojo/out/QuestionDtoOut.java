package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.QuestionDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("题目表OUT")
public class QuestionDtoOut extends QuestionDto {
}
