package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.ConstantDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@ApiModel("常量表OUT")
@ToString(callSuper = true)
public class ConstantDtoOut extends ConstantDto {

    @ApiModelProperty("值数组")
    private List<ConstantDto> values;
}
