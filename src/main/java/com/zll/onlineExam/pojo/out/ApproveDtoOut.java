package com.zll.onlineExam.pojo.out;

import com.zll.onlineExam.pojo.dto.ApproveDto;
import io.swagger.annotations.ApiModel;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("点赞OUT")
@ToString(callSuper = true)
public class ApproveDtoOut extends ApproveDto {
}
