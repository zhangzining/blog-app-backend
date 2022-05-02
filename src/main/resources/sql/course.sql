CREATE TABLE `course`
(
    `id`              bigint(20)   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `creator`         varchar(32)  NOT NULL COMMENT '创建者',
    `course_name`     varchar(50)  NOT NULL COMMENT '课程名称',
    `course_position` varchar(500) NOT NULL COMMENT '课程地点',
    `teacher_name`    varchar(40)  NOT NULL COMMENT '课程老师',
    `course_day`      varchar(2)   NOT NULL COMMENT '课程日 1-7',
    `start_section`   varchar(2)   NOT NULL COMMENT '课程开始节数',
    `end_section`     varchar(2)   NOT NULL COMMENT '课程结束节数',
    `remark`          varchar(100) NOT NULL COMMENT '备注',
    `status`          tinyint(4)   NOT NULL DEFAULT '1' COMMENT '记录状态 0 失效 1 有效',
    `create_time`     timestamp    NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='课程表';

