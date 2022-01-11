CREATE TABLE `delete_message`
(
    `rid`          bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `mid`          bigint(20)  NOT NULL COMMENT '消息表主键id',
    `receiver_uid` varchar(32) NOT NULL COMMENT '接受者',
    `create_time`  timestamp   NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`rid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='已删消息表';

create index delete_message_mid_index on delete_message (`rid`);