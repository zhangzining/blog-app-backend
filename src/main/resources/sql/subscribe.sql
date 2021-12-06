drop table if exists subscribe;
CREATE TABLE `subscribe`
(
    `sid`         bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `from_uid`       varchar(40) NOT NULL COMMENT '关注者',
    `to_uid`       varchar(40) NOT NULL COMMENT '被关注',
    `status`      tinyint(4)  NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp   NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`sid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='关注表'