CREATE TABLE `history`
(
    `hid`                bigint(20)   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `uid`                varchar(32)  NOT NULL COMMENT '访问者',
    `nickname`           varchar(32)  NOT NULL COMMENT '访问者昵称',
    `ip`                 varchar(80)  NOT NULL COMMENT '访问ip',
    `api`                varchar(200) NOT NULL COMMENT '访问接口',
    `request_content`    text         NOT NULL COMMENT '请求内容',
    `response_http_code` varchar(30)  NOT NULL COMMENT '返回结果Code',
    `response_content`   text         NOT NULL COMMENT '返回结果',
    `status`             tinyint(4)   NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time`        timestamp    NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`hid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='点赞表'