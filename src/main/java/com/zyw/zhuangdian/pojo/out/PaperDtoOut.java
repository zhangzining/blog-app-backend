package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.PaperDto;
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
@ApiModel("试卷表OUT")
public class PaperDtoOut extends PaperDto {
    @ApiModelProperty("题目")
    List<QuestionDtoOut> questions;
    @ApiModelProperty("题目数量")
    Integer questionCount;
    @ApiModelProperty("题目总分")
    Integer totalScore;
}
