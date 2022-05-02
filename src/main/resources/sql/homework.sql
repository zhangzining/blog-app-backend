CREATE TABLE `homework`
(
    `id`          bigint(20)   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `title`       varchar(50)  NOT NULL COMMENT '作业标题',
    `source`      varchar(100) NOT NULL COMMENT '作业来源',
    `section`     varchar(100) NOT NULL COMMENT '作业章节',
    `knowledge`   varchar(100) NOT NULL COMMENT '知识点',
    `tag`         varchar(40)  NOT NULL COMMENT '作业标签',
    `status`      tinyint(4)   NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp    NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='作业表';

