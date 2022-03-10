CREATE TABLE `question`
(
    `qid`         bigint(20)   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `pid`         bigint(20)   NOT NULL COMMENT '试卷id',
    `title`       varchar(50)  NOT NULL COMMENT '题目标题',
    `score`       varchar(10)  NOT NULL COMMENT '题目分值',
    `type`        varchar(20)  NOT NULL COMMENT '题目类型 关联constant表',
    `option1`     varchar(40) NOT NULL COMMENT '选项1',
    `option2`     varchar(40) NOT NULL COMMENT '选项2',
    `option3`     varchar(40) NOT NULL COMMENT '选项3',
    `option4`     varchar(40) NOT NULL COMMENT '选项4',
    `answers`     varchar(50)  NOT NULL COMMENT '答案 用,分割',
    `status`      tinyint(4)   NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp    NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`qid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='题目表';

