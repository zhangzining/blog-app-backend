package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.FavouriteDto;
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
