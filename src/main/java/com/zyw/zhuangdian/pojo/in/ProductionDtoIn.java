package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.ProductionDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("产品表IN")
public class ProductionDtoIn extends ProductionDto {

}
