package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.ArticleDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ArticleDtoIn extends ArticleDto {
    @ApiModelProperty("当前登录用户")
    private String currentUid;
    @ApiModelProperty("当前登录用户")
    private String uid;
    @ApiModelProperty("获得积分")
    private Integer gainBonusScore;
}
