package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.QuestionDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("题目表IN")
@NoArgsConstructor
public class QuestionDtoIn extends QuestionDto {
    @ApiModelProperty("做题的用户")
    private String uid;
}
