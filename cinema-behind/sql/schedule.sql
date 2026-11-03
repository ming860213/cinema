-- 排片表
-- 数据库：cinema_db（application-dev.yml 中配置）

CREATE TABLE IF NOT EXISTS `schedule` (
    `id`          BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `movie_id`    BIGINT        NOT NULL COMMENT '电影id',
    `hall_id`     BIGINT        NOT NULL COMMENT '影厅id',
    `begin_time`  DATETIME      NOT NULL COMMENT '开场时间',
    `end_time`    DATETIME      NOT NULL COMMENT '散场时间',
    `base_price`  DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '本场基础票价，单位元',
    `language`    VARCHAR(20)   DEFAULT NULL COMMENT '语言版本，如 国语/英语/粤语/IMAX',
    `status`      TINYINT       NOT NULL DEFAULT 1 COMMENT '状态：0取消 1正常',
    `create_time` DATETIME      DEFAULT NULL COMMENT '创建时间',
    `update_time` DATETIME      DEFAULT NULL COMMENT '修改时间',
    `create_user` BIGINT        DEFAULT NULL COMMENT '创建人员工id',
    `update_user` BIGINT        DEFAULT NULL COMMENT '修改人员工id',
    PRIMARY KEY (`id`),
    KEY `idx_movie_begin` (`movie_id`, `begin_time`),
    KEY `idx_hall_begin` (`hall_id`, `begin_time`),
    KEY `idx_begin_time` (`begin_time`),
    KEY `idx_status` (`status`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '排片表';
