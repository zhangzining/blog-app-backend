package com.zyw.zhuangdian.pojo.in;

import com.zyw.zhuangdian.pojo.dto.FavouriteDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("收藏IN")
public class FavouriteDtoIn extends FavouriteDto {
}
