package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.UserDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@ApiModel("用户信息OUT")
public class UserDtoOut extends UserDto {
}
