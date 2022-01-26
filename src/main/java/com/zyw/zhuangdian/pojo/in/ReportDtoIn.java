package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.ReportDto;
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
