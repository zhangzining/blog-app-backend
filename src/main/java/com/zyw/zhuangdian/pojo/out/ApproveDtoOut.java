package com.zyw.zhuangdian.pojo.out;

import com.zyw.zhuangdian.pojo.dto.ApproveDto;
import io.swagger.annotations.ApiModel;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("点赞OUT")
@ToString(callSuper = true)
public class ApproveDtoOut extends ApproveDto {
}
