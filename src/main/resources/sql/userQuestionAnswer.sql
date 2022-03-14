CREATE TABLE `user_question_answer`
(
    `id`          bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `uid`         varchar(32) NOT NULL COMMENT '答题人uid',
    `qid`         bigint(20)  NOT NULL COMMENT '题目qid',
    `pid`         bigint(20)  NOT NULL COMMENT '试卷qid',
    `answer`      varchar(50) NOT NULL COMMENT '答案 用!^!分割',
    `is_correct`  tinyint(4)  NOT NULL COMMENT '是否正确 0 错误 1 正确',
    `status`      tinyint(4)  NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp   NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='用户答案表';