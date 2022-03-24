CREATE TABLE `carousel`
(
    `cid`           bigint(20)   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `title`         varchar(50)  NOT NULL COMMENT '标题',
    `picture`       varchar(100) NOT NULL COMMENT '图片',
    `type`          varchar(20)  NOT NULL COMMENT '类型',
    `to_id`         bigint(20)   NULL COMMENT '关联Id',
    `preview_title` varchar(50)  NULL COMMENT '内容标题',
    `status`        tinyint(4)   NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 可见 2 隐藏',
    `create_time`   timestamp    NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`cid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='轮播表'