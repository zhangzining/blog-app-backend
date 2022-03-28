package com.zyw.zhuangdian.pojo.in;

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
@ApiModel("产品表IN")
public class ProductionDtoIn extends ProductionDto {
    @ApiModelProperty("当前登录用户")
    private String currentUid;
    @ApiModelProperty("当前登录用户")
    private String uid;
    @ApiModelProperty("兑换花费积分")
    private Integer exchangeScore;
}
