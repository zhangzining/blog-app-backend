package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.UserDto;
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
@ApiModel("用户信息OUT")
public class UserDtoOut extends UserDto {
    @ApiModelProperty("当前用户是否关注了该用户")
    private Integer subscribed;
    @ApiModelProperty("关注数")
    private Integer subscribeCount;
    @ApiModelProperty("被关注数")
    private Integer subscriberCount;
    @ApiModelProperty("文章数")
    private Integer articleCount;
}
