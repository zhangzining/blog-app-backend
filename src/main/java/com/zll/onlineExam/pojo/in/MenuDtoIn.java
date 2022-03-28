package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.MenuDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("菜单配置表IN")
public class MenuDtoIn extends MenuDto {
}
