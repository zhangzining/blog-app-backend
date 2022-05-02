package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.HomeworkDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

/**
 * @name HomeworkDtoOut
 * @date 2022/4/28 15:13
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HomeworkDtoOut extends HomeworkDto {
    @ApiModelProperty("题目")
    private List<QuestionDtoOut> questions;
    @ApiModelProperty("题目数量")
    private Integer questionCount;
    @ApiModelProperty("题目总分")
    private Double totalScore;
    @ApiModelProperty("答对题数")
    private Integer userCorrectCount;
    @ApiModelProperty("完成时间")
    private Date finishTime;
    @ApiModelProperty("总成绩")
    private String userTotalScore;
    @ApiModelProperty("答题者")
    private String committerId;
    @ApiModelProperty("答题者")
    private String committerName;

}
