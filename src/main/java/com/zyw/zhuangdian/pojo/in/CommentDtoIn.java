package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.CommentDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("评论表IN")
@NoArgsConstructor
public class CommentDtoIn extends CommentDto {
    @ApiModelProperty("当前登录用户")
    private String currentUid;
}
