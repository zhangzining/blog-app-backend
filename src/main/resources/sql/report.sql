CREATE TABLE `report`
(
    `rid`         bigint(20)   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `from_uid`    varchar(32)  NOT NULL COMMENT '投诉人id',
    `out_id`      bigint(20)  NULL COMMENT '内容id',
    `type`        varchar(20)  NOT NULL COMMENT '内容类型',
    `reason`      varchar(40)  NOT NULL COMMENT '投诉理由',
    `content`     varchar(300) NOT NULL COMMENT '投诉内容',
    `result`      varchar(300) NULL COMMENT '处理意见',
    `pics`        varchar(200) NULL COMMENT '图片',
    `process`     varchar(2)   NOT NULL DEFAULT '0' COMMENT '处理状态 0 新建 1 驳回 2 已处理',
    `status`      tinyint(4)   NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp    NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`rid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='投诉表';

