package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.CommentDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("评论表IN")
public class CommentDtoIn extends CommentDto {
}
