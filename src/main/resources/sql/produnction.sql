CREATE TABLE `production`
(
    `pid`         bigint(20)                     NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `title`       varchar(40) CHARACTER SET utf8 NOT NULL COMMENT '产品名称',
    `brand`       varchar(40) CHARACTER SET utf8 NOT NULL COMMENT '品牌',
    `type`        varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '产品类型',
    `size`        varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '产品规格',
    `price`       varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '产品参考价格',
    `usage`       varchar(50) CHARACTER SET utf8 NULL COMMENT '产品主要功效',
    `for_skin`    varchar(50) CHARACTER SET utf8 NULL COMMENT '产品适合肤质',
    `pictures`    text CHARACTER SET utf8        NULL COMMENT '产品图片',
    `status`      tinyint(4)                     NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 未读 2 已读',
    `create_time` timestamp                      NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`pid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='产品表'
