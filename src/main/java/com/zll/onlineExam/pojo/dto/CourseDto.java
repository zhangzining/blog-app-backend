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
@ApiModel("课程表")
public class CourseDto extends PageDto{
    @ApiModelProperty("主键id")
    private Long id;
    @ApiModelProperty("创建者ID 32")
    private String creator;
    @ApiModelProperty("课程名称")
    private String courseName;
    @ApiModelProperty("课程地点")
    private String coursePosition;
    @ApiModelProperty("课程老师")
    private String teacherName;
    @ApiModelProperty("课程日 1-7")
    private Integer courseDay;
    @ApiModelProperty("课程开始节数")
    private Integer startSection;
    @ApiModelProperty("课程结束节数")
    private Integer endSection;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("记录状态 0 失效 1 有效")
    private int status = ServiceConstant.STATUS_VALID;
    @ApiModelProperty("创建时间")
    private Date createTime;

}
