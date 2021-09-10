CREATE TABLE `user`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `uid`         varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '用户id',
    `username`    varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '用户登录名',
    `nickname`    varchar(20) CHARACTER SET utf8  DEFAULT NULL COMMENT '用户昵称',
    `password`    varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '加密后的密码',
    `salt`        varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '加密用的盐',
    `avatar`      varchar(40) CHARACTER SET utf8  DEFAULT NULL COMMENT '头像文件名',
    `birthday`    date                            DEFAULT NULL COMMENT '生日',
    `gender`      tinyint(4) DEFAULT NULL COMMENT '性别',
    `email`       varchar(40) CHARACTER SET utf8  DEFAULT NULL COMMENT '邮箱',
    `phone`       varchar(20) CHARACTER SET utf8  DEFAULT NULL COMMENT '手机号',
    `token`       varchar(250) CHARACTER SET utf8 DEFAULT NULL COMMENT 'token',
    `description` varchar(50) CHARACTER SET utf8  DEFAULT NULL COMMENT '个性签名',
    `skin_type`   varchar(30) CHARACTER SET utf8  DEFAULT NULL COMMENT '用户肤质',
    `privilege`   tinyint(4) NOT NULL DEFAULT '1' COMMENT '用户权限 0 禁用 1 普通 2 管理员 3 admin',
    `status`      tinyint(4) NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `user_username_uindex` (`username`),
    UNIQUE KEY `user_email_uindex` (`email`),
    UNIQUE KEY `user_phone_uindex` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户信息表'
