package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.MenuDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("菜单配置表OUT")
public class MenuDtoOut extends MenuDto{
    private List<MenuDto> subMenu;
}
