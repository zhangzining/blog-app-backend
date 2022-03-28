package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.CommentDto;
import com.zll.onlineExam.pojo.dto.UserDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@ApiModel("评论表OUT")
@ToString(callSuper = true)
public class CommentDtoOut extends CommentDto {
    @ApiModelProperty("评论者信息")
    private UserDto user;
    @ApiModelProperty("点赞数")
    private Integer approveCount;
    @ApiModelProperty("当前用户是否已点赞")
    private Integer approved;
}
