package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.UserPaperScoreDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("用户成绩表IN")
public class UserPaperScoreDtoIn extends UserPaperScoreDto {
}
