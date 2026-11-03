-- 座位表
-- 数据库：cinema_db（application-dev.yml 中配置）

CREATE TABLE IF NOT EXISTS `seat` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `hall_id`     BIGINT       NOT NULL COMMENT '所属影厅id',
    `row_num`     INT          NOT NULL COMMENT '排号，从1开始',
    `col_num`     INT          NOT NULL COMMENT '列号（座位号），从1开始',
    `seat_name`   VARCHAR(50)  NOT NULL COMMENT '座位显示名，如 3排8座',
    `type`        TINYINT      NOT NULL DEFAULT 1 COMMENT '座位类型：1普通座 2情侣座 3无障碍座',
    `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：0停用 1启用',
    `create_time` DATETIME     DEFAULT NULL COMMENT '创建时间',
    `update_time` DATETIME     DEFAULT NULL COMMENT '修改时间',
    `create_user` BIGINT       DEFAULT NULL COMMENT '创建人员工id',
    `update_user` BIGINT       DEFAULT NULL COMMENT '修改人员工id',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_hall_position` (`hall_id`, `row_num`, `col_num`),
    KEY `idx_hall_id` (`hall_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '座位表';
