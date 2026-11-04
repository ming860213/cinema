-- 影厅表
-- 数据库：cinema_db（application-dev.yml 中配置）

CREATE TABLE IF NOT EXISTS `hall` (
    `id`          BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`        VARCHAR(50) NOT NULL COMMENT '影厅名称',
    `type`        TINYINT     NOT NULL DEFAULT 1 COMMENT '影厅类型：1普通厅 2 IMAX厅 3 杜比厅',
    `row_count`   INT         NOT NULL COMMENT '排数',
    `col_count`   INT         NOT NULL COMMENT '每排座位数',
    `status`      TINYINT     NOT NULL DEFAULT 1 COMMENT '状态：0停用 1启用',
    `create_time` DATETIME    DEFAULT NULL COMMENT '创建时间',
    `update_time` DATETIME    DEFAULT NULL COMMENT '修改时间',
    `create_user` BIGINT      DEFAULT NULL COMMENT '创建人员工id',
    `update_user` BIGINT      DEFAULT NULL COMMENT '修改人员工id',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_hall_name` (`name`),
    KEY `idx_status` (`status`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '影厅表';
