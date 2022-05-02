package com.zll.onlineExam.pojo.dto;

import com.zll.onlineExam.constant.ServiceConstant;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @name homeworkDto
 * @date 2022/4/28 15:08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("作业信息")
public class HomeworkDto extends PageDto{
    @ApiModelProperty("主键id")
    private Long id;
    @ApiModelProperty("作业标题")
    private String title;
    @ApiModelProperty("作业来源")
    private String source;
    @ApiModelProperty("作业章节")
    private String section;
    @ApiModelProperty("知识点")
    private String knowledge;
    @ApiModelProperty("作业标签")
    private String tag;
    @ApiModelProperty("记录状态 0 失效 1 有效")
    private int status = ServiceConstant.STATUS_VALID;
    @ApiModelProperty("创建时间")
    private Date createTime;
}
