CREATE TABLE `read_article`
(
    `id`               bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `aid`              bigint(20)  NOT NULL COMMENT '文章表主键id',
    `uid`              varchar(32) NOT NULL COMMENT '用户id',
    `gain_bonus_score` int              DEFAULT 0 COMMENT '获得积分',
    `create_time`      timestamp   NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='已读文章表';
