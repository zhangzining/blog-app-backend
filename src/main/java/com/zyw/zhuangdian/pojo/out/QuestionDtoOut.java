package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.QuestionDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("题目表OUT")
public class QuestionDtoOut extends QuestionDto {

    @ApiModelProperty("用户答案 用,分割")
    private String userAnswers;
    @ApiModelProperty("是否正确 0 错误 1 正确")
    private Integer isCorrect;
}
