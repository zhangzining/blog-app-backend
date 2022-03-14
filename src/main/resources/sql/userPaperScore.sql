CREATE TABLE `user_paper_score`
(
    `id`            bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `uid`           varchar(32) NOT NULL COMMENT '答题人uid',
    `pid`           bigint(20)  NOT NULL COMMENT '试卷pid',
    `total_score`   varchar(10) NOT NULL COMMENT '总成绩',
    `cost_time`     varchar(10) NOT NULL COMMENT '所用时长',
    `correct_count` int         NOT NULL COMMENT '答对题数',
    `status`        tinyint(4)  NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time`   timestamp   NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='用户成绩表';