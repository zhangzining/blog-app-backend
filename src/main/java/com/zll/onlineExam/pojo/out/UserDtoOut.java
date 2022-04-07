package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.UserDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@ApiModel("用户信息OUT")
@ToString(callSuper = true)
public class UserDtoOut extends UserDto {
    @ApiModelProperty("当前用户是否关注了该用户")
    private Integer subscribed;
    @ApiModelProperty("关注数")
    private Integer subscribeCount;
    @ApiModelProperty("被关注数")
    private Integer subscriberCount;
    @ApiModelProperty("文章数")
    private Integer articleCount;
    @ApiModelProperty("已读文章数")
    private Integer readCount;
    @ApiModelProperty("已做测试数")
    private Integer examCount;
}
