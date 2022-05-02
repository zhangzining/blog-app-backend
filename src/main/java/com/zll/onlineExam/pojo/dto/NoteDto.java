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
@ApiModel("笔记信息")
public class NoteDto extends PageDto {
    @ApiModelProperty("主键id")
    private Long id;
    @ApiModelProperty("创建者ID 32")
    private String creator;
    @ApiModelProperty("标题 50")
    private String title;
    @ApiModelProperty("内容")
    private String content;
    @ApiModelProperty("标签")
    private String tag;
    @ApiModelProperty("重要度 0-5")
    private String importance;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("备用字段")
    private String backup;
    @ApiModelProperty("记录状态 0 失效 1 有效")
    private int status = ServiceConstant.STATUS_VALID;
    @ApiModelProperty("创建时间")
    private Date createTime;
    @ApiModelProperty("修改时间")
    private Date updateTime;

}
