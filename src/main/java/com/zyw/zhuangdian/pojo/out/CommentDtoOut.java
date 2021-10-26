package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.CommentDto;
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
@ApiModel("评论表OUT")
public class CommentDtoOut extends CommentDto {
    @ApiModelProperty("评论者信息")
    private UserDto user;
    @ApiModelProperty("点赞数")
    private Integer approveCount;
    @ApiModelProperty("当前用户是否已点赞")
    private Integer approved;
}
