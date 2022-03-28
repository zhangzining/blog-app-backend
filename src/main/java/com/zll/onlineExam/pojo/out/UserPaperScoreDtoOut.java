package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.UserPaperScoreDto;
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
@ApiModel("用户成绩表OUT")
public class UserPaperScoreDtoOut extends UserPaperScoreDto {

    @ApiModelProperty("答题人昵称")
    private String nickname;
    @ApiModelProperty("答题人头像")
    private String avatar;
    @ApiModelProperty("所做试卷")
    private List<PaperDtoOut> paper;
    @ApiModelProperty("所做答案")
    private List<UserQuestionAnswerDtoOut> answers;
}
