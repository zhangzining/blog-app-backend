CREATE TABLE `menu`
(
    `mid`         bigint(20)  NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `title`       varchar(30) NOT NULL COMMENT '菜单名称',
    `icon`        varchar(30)          DEFAULT NULL COMMENT '图标',
    `route`       varchar(50)          DEFAULT NULL COMMENT '路径',
    `level`       tinyint(4)  NOT NULL COMMENT '菜单级别',
    `privilege`   tinyint(4)  NOT NULL COMMENT '权限',
    `status`      tinyint(4)  NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp   NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`mid`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='菜单配置表'