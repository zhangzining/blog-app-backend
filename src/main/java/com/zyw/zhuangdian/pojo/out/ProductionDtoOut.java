package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.ProductionDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@ApiModel("产品表OUT")
@ToString(callSuper = true)
public class ProductionDtoOut extends ProductionDto {
    @ApiModelProperty("产品图片")
    private List<String> pictureList;
    @ApiModelProperty("品牌中文名")
    private String brandName;

    @ApiModelProperty("收藏状态")
    private Integer favourite;
    @ApiModelProperty("收藏数")
    private Integer favouriteCount;
    @ApiModelProperty("平均分")
    private String avgScore;
    @ApiModelProperty("兑换花费积分")
    private Integer exchangeScore;
}
