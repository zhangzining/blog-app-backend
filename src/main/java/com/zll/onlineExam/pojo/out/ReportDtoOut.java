package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.ReportDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("投诉OUT")
@ToString(callSuper = true)
public class ReportDtoOut extends ReportDto {
    @ApiModelProperty("用户昵称")
    private String nickname;
    @ApiModelProperty("投诉类型")
    private String reasonValue;
}
