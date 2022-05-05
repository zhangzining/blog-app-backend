package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.PaperDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("试卷表IN")
public class PaperDtoIn extends PaperDto {
    @ApiModelProperty("设计的题目")
    private List<QuestionDtoIn> questions;
    @ApiModelProperty("用户做的答案")
    private List<UserQuestionAnswerDtoIn> userAnswers;
    @ApiModelProperty("做题的用户")
    private String uid;
    @ApiModelProperty("做题的时长")
    private String costTime;
    @ApiModelProperty("查询题目")
    private String QueryQuestion;

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }
}
