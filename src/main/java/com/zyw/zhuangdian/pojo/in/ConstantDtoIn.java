package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.ConstantDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("常量表IN")
public class ConstantDtoIn extends ConstantDto {
    @ApiModelProperty("新键")
    private String newKey;
}
