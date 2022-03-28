package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.UserPaperScoreDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("用户成绩表IN")
public class UserPaperScoreDtoIn extends UserPaperScoreDto {
}
