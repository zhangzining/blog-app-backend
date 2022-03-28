package com.zll.onlineExam.pojo.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@ApiModel("分页dto")
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class PageDto implements Serializable {
    public static final int DEFAULT_PAGE = -1;

    @ApiModelProperty("分页所在页数")
    private int page = DEFAULT_PAGE;
    @ApiModelProperty("每页行数")
    private int row;
    @ApiModelProperty("总记录数")
    private int total;
    @ApiModelProperty("分页后页数")
    private int records;
}
