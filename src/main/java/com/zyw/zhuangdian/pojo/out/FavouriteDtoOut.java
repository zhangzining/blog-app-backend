package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.FavouriteDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("收藏OUT")
@NoArgsConstructor
public class FavouriteDtoOut extends FavouriteDto {

    @ApiModelProperty("收藏的商品")
    List<ProductionDtoOut> productions;
    @ApiModelProperty("收藏的文章")
    List<ArticleDtoOut> articles;

}
