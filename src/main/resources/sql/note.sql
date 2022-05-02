CREATE TABLE `note`
(
    `id`          bigint(20)   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `creator`     varchar(32)  NOT NULL COMMENT '创建者',
    `title`       varchar(50)  NOT NULL COMMENT '标题',
    `content`     varchar(500) NOT NULL COMMENT '内容',
    `tag`         varchar(40)  NOT NULL COMMENT '标签',
    `importance`  varchar(2)   NOT NULL COMMENT '重要度 0-5',
    `remark`      varchar(100) NOT NULL COMMENT '备注',
    `backup`      varchar(100) NOT NULL COMMENT '备用字段',
    `status`      tinyint(4)   NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp    NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` timestamp    NULL COMMENT '修改时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='笔记表';

