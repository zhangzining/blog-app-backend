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
@ApiModel("用户答案表")
public class UserQuestionAnswerDto extends PageDto{
    @ApiModelProperty("主键id")
    private Long id;
    @ApiModelProperty("答题人uid")
    private String uid;
    @ApiModelProperty("试卷pid")
    private Long pid;
    @ApiModelProperty("题目qid")
    private Long qid;
    @ApiModelProperty("答案 用!^!分割")
    private String answer;
    @ApiModelProperty("是否正确 0 错误 1 正确")
    private Integer isCorrect;
    @ApiModelProperty("记录状态 0 失效 1 有效")
    private int status = ServiceConstant.MESSAGE_UNREAD;
    @ApiModelProperty("创建时间")
    private Date createTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public Long getQid() {
        return qid;
    }

    public void setQid(Long qid) {
        this.qid = qid;
    }

    public Long getPid() {
        return pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }
}

