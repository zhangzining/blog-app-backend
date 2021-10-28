package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.FavouriteDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("收藏OUT")
public class FavouriteDtoOut extends FavouriteDto {

}
