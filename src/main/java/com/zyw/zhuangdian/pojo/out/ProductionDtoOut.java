package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.ProductionDto;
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
@NoArgsConstructor
@ApiModel("产品表OUT")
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
}
