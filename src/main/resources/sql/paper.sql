CREATE TABLE `paper`
(
    `pid`         bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `title`       varchar(50) NOT NULL COMMENT '试卷标题',
    `summary`     varchar(50) NOT NULL COMMENT '试卷简介',
    `type`        varchar(20) NOT NULL COMMENT '试卷类型 limited unlimited',
    `duration`    varchar(10) NOT NULL COMMENT '试卷时长 分钟',
    `expire_time` varchar(30) NOT NULL COMMENT '过期时间',
    `tag`         varchar(30) NOT NULL COMMENT '试卷标签',
    `status`      tinyint(4)  NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp   NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`pid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='试卷表';

