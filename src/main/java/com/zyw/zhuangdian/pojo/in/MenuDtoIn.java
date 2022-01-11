package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.MenuDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("菜单配置表IN")
public class MenuDtoIn extends MenuDto {
}
