package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.User;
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
@ApiModel("用户信息IN")
public class UserIn extends User {

    @ApiModelProperty("是否记住登录")
    private boolean remember;

}
