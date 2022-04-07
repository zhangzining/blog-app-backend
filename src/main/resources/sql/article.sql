CREATE TABLE `article`
(
    `aid`         bigint(20)   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `publisher`   varchar(32)  NOT NULL COMMENT '创建者id',
    `title`       varchar(50)  NOT NULL COMMENT '标题',
    `cover_image` varchar(32)  NULL COMMENT '封面图片',
    `content`     text         NOT NULL COMMENT '内容',
    `type`        varchar(20)  NOT NULL COMMENT '文章类型',
    `pid`         bigint(20)   NULL COMMENT '关联产品Id',
    `tags`        varchar(200) NULL COMMENT '标签',
    `bonus_time`  varchar(50)  NULL COMMENT '奖励时间',
    `bonus_score` varchar(50)  NULL COMMENT '奖励分数',
    `status`      tinyint(4)   NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 可见 2 隐藏',
    `create_time` timestamp    NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`aid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='文章表'