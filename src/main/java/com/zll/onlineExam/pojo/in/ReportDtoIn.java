package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.ReportDto;
import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("投诉IN")
@ToString(callSuper = true)
public class ReportDtoIn extends ReportDto {
}
