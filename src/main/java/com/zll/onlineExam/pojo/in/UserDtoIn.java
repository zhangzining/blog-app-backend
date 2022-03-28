package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.UserDto;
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
public class UserDtoIn extends UserDto {

    @ApiModelProperty("是否记住登录")
    private boolean remember;
    @ApiModelProperty("验证码")
    private String verifyCode;
    @ApiModelProperty("关注者ID")
    private String fromUid;

}
