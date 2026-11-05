-- 场次座位表（排片 × 座位的库存记录）
-- 数据库：cinema_db（application-dev.yml 中配置）

CREATE TABLE IF NOT EXISTS `schedule_seat` (
    `id`               BIGINT   NOT NULL AUTO_INCREMENT COMMENT '主键',
    `schedule_id`      BIGINT   NOT NULL COMMENT '场次id',
    `seat_id`          BIGINT   NOT NULL COMMENT '座位id',
    `status`           TINYINT  NOT NULL DEFAULT 0 COMMENT '状态：0空闲 1锁定 2已售',
    `order_id`         BIGINT      DEFAULT NULL COMMENT '关联订单id',
    `lock_expire_time` DATETIME     DEFAULT NULL COMMENT '锁定超时时间',
    `create_time`      DATETIME     DEFAULT NULL COMMENT '创建时间',
    `update_time`      DATETIME     DEFAULT NULL COMMENT '修改时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_schedule_seat` (`schedule_id`, `seat_id`),
    KEY `idx_schedule_status` (`schedule_id`, `status`),
    KEY `idx_order_id` (`order_id`),
    KEY `idx_lock_expire` (`status`, `lock_expire_time`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '场次座位表';
