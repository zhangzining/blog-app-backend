package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.ConstantDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("常量表OUT")
public class ConstantDtoOut extends ConstantDto {

    @ApiModelProperty("值数组")
    private List<ConstantDto> values;
}
