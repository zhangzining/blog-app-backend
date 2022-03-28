package com.zll.onlineExam.pojo.dto;

import com.zll.onlineExam.constant.ServiceConstant;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户成绩表")
public class UserPaperScoreDto extends PageDto{
    @ApiModelProperty("主键id")
    private Long id;
    @ApiModelProperty("答题人uid")
    private String uid;
    @ApiModelProperty("试卷pid")
    private Long pid;
    @ApiModelProperty("总成绩")
    private String totalScore;
    @ApiModelProperty("答对题数")
    private Integer correctCount;
    @ApiModelProperty("所用时长")
    private String costTime;
    @ApiModelProperty("记录状态 0 失效 1 有效")
    private int status = ServiceConstant.STATUS_VALID;
    @ApiModelProperty("创建时间")
    private Date createTime;
}
