package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.FavouriteDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("收藏OUT")
@NoArgsConstructor
@ToString(callSuper = true)
public class FavouriteDtoOut extends FavouriteDto {

    @ApiModelProperty("收藏的商品")
    List<ProductionDtoOut> productions;
    @ApiModelProperty("收藏的文章")
    List<ArticleDtoOut> articles;

}
