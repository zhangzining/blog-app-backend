package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.ArticleDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("文章详情OUT")
@ToString(callSuper = true)
@NoArgsConstructor
public class ArticleDtoOut extends ArticleDto {
    @ApiModelProperty("发布者")
    private UserDtoOut publisherUser;
    @ApiModelProperty("点赞状态")
    private Integer approved;
    @ApiModelProperty("点赞数")
    private Integer approveCount;
    @ApiModelProperty("收藏状态")
    private Integer favourite;
    @ApiModelProperty("收藏数")
    private Integer favouriteCount;
    @ApiModelProperty("是否关注")
    private Integer subscribed;
    @ApiModelProperty("评论数")
    private Integer commentCount;
    @ApiModelProperty("获得积分")
    private Integer gainBonusScore;
}
