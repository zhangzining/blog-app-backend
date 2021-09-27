CREATE TABLE `constant`
(
    `cid`         bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `key`         varchar(40) NOT NULL COMMENT '类目',
    `key_name`    varchar(40)          DEFAULT NULL COMMENT '类目注释',
    `value`       varchar(40) NOT NULL COMMENT '值',
    `value_name`  varchar(40)          DEFAULT NULL COMMENT '值注释',
    `status`      tinyint(4)  NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp   NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`cid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='常量信息表'