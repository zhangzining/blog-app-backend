CREATE TABLE `favourite`
(
    `fid`         bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `from_uid`     varchar(32) NOT NULL COMMENT '点赞者id',
    `to_aid`       bigint(20)  NOT NULL COMMENT '点赞内容id',
    `type`        text        NOT NULL COMMENT '类型',
    `status`      tinyint(4)  NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 可见 2 隐藏',
    `create_time` timestamp   NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`fid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='收藏表'