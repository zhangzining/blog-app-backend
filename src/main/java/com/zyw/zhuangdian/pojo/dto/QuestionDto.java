package com.zyw.zhuangdian.pojo.dto;

import com.zyw.zhuangdian.constant.ServiceConstant;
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
@ApiModel("题目表")
public class QuestionDto extends PageDto{

    @ApiModelProperty("主键id")
    private Long qid;
    @ApiModelProperty("试卷id")
    private Long pid;
    @ApiModelProperty("题目标题")
    private String title;
    @ApiModelProperty("题目分值")
    private String score;
    @ApiModelProperty("题目类型 关联constant表")
    private String type;
    @ApiModelProperty("选项1")
    private String option1;
    @ApiModelProperty("选项2")
    private String option2;
    @ApiModelProperty("选项3")
    private String option3;
    @ApiModelProperty("选项4")
    private String option4;
    @ApiModelProperty("答案 用,分割")
    private String answers;
    @ApiModelProperty("记录状态 0 失效 1 有效")
    private int status = ServiceConstant.MESSAGE_UNREAD;
    @ApiModelProperty("创建时间")
    private Date createTime;
}
