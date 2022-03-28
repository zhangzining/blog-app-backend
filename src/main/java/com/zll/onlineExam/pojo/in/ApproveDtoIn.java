package com.zll.onlineExam.pojo.in;

import com.zll.onlineExam.pojo.dto.ApproveDto;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@ApiModel("点赞IN")
public class ApproveDtoIn extends ApproveDto {
}
