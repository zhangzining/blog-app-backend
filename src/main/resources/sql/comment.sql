CREATE TABLE `comments`
(
    `cid`         bigint(20)    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `aid`         bigint(20)    NOT NULL COMMENT '文章id',
    `uid`         varchar(32)   NOT NULL COMMENT '评论者id',
    `content`     text          NOT NULL COMMENT '评论内容',
    `pics`        varchar(200)           DEFAULT NULL COMMENT '评论图片',
    `type`        varchar(20)   NOT NULL COMMENT '评论类型',
    `score`       decimal(2, 1) NOT NULL COMMENT '评分',
    `status`      tinyint(4)    NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp     NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`cid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='评论表'