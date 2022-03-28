package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.ProductionDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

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
