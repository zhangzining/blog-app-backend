package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.MenuDto;
import io.swagger.annotations.ApiModel;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@ApiModel("菜单配置表OUT")
@ToString(callSuper = true)
public class MenuDtoOut extends MenuDto{
    private List<MenuDto> subMenu;
}
