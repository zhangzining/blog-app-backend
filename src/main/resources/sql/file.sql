CREATE TABLE `file`
(
    `fid`          bigint(20)                     NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `file_md5`    varchar(40) CHARACTER SET utf8 NOT NULL COMMENT '文件MD5',
    `file_name`   varchar(40) CHARACTER SET utf8 NOT NULL COMMENT '保存的文件名',
    `file_type`   varchar(10) CHARACTER SET utf8 NOT NULL COMMENT '保存的文件扩展名',
    `status`      tinyint(4)                     NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time` timestamp                      NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`fid`),
    UNIQUE KEY `file_md5_uindex` (`file_md5`),
    UNIQUE KEY `file_name_uindex` (`file_name`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='文件信息表'