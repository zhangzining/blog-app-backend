CREATE TABLE `exchange_production`
(
    `id`               bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `pid`              bigint(20)  NOT NULL COMMENT '产品表主键id',
    `uid`              varchar(32) NOT NULL COMMENT '用户id',
    `exchange_score`   int NOT NULL COMMENT '兑换花费积分',
    `create_time`      timestamp   NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='产品兑换表';
