package com.zll.onlineExam.pojo.out;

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
@ApiModel("试卷表OUT")
public class PaperDtoOut extends PaperDto {
    @ApiModelProperty("题目")
    private List<QuestionDtoOut> questions;
    @ApiModelProperty("题目数量")
    private Integer questionCount;
    @ApiModelProperty("题目总分")
    private Double totalScore;
    @ApiModelProperty("答对题数")
    private Integer userCorrectCount;
    @ApiModelProperty("所用时长")
    private String userCostTime;
    @ApiModelProperty("总成绩")
    private String userTotalScore;
    @ApiModelProperty("答题者")
    private String committerId;
    @ApiModelProperty("答题者")
    private String committerName;
}
