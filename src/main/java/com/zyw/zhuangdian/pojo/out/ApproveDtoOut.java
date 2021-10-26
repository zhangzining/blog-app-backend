package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.ApproveDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("点赞OUT")
public class ApproveDtoOut extends ApproveDto {
}
