CREATE TABLE `message`
(
    `mid`         bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `from_uid`    varchar(32) NOT NULL COMMENT '发送者',
    `to_uid`      varchar(32) NOT NULL COMMENT '接受者',
    `title`       varchar(32) NOT NULL COMMENT '标题',
    `type`        varchar(20) NOT NULL COMMENT '消息类型',
    `content`     text        NULL COMMENT '消息内容',
    `status`      tinyint(4)  NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 未读 2 已读 3 保存未发布',
    `create_time` timestamp   NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`mid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='消息表'
