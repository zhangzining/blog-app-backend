package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.HomeworkDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

/**
 * @name homeworkDto
 * @date 2022/4/28 15:08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
//@NoArgsConstructor
public class HomeworkDtoIn extends HomeworkDto {
    @ApiModelProperty("设计的题目")
    private List<QuestionDtoIn> questions;
    @ApiModelProperty("用户做的答案")
    private List<UserQuestionAnswerDtoIn> userAnswers;
    @ApiModelProperty("做题的用户")
    private String uid;

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }
}
