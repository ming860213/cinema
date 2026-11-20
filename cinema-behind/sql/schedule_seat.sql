-- 场次座位表（排片 × 座位的库存记录）
-- 数据库：cinema_db（application-dev.yml 中配置）

CREATE TABLE IF NOT EXISTS `schedule_seat` (
    `id`               BIGINT   NOT NULL AUTO_INCREMENT COMMENT '主键',
    `schedule_id`      BIGINT   NOT NULL COMMENT '场次id',
    `seat_id`          BIGINT   NOT NULL COMMENT '座位id',
    `price`            DECIMAL(10, 2) NOT NULL DEFAULT 0 COMMENT '该座位在该场次的售价（生成库存时定价快照，VIP座=基础价×1.5）',
    `status`           TINYINT  NOT NULL DEFAULT 0 COMMENT '状态：0空闲 1锁定 2已售',
    `order_num`        VARCHAR(32)  DEFAULT NULL COMMENT '关联订单号（orders.number）',
    `lock_user_id`     BIGINT       DEFAULT NULL COMMENT '锁定人用户id（仅锁定状态有值）',
    `lock_expire_time` DATETIME     DEFAULT NULL COMMENT '锁定超时时间',
    `create_time`      DATETIME     DEFAULT NULL COMMENT '创建时间',
    `create_user`      BIGINT       DEFAULT NULL COMMENT '创建人id',
    `update_time`      DATETIME     DEFAULT NULL COMMENT '修改时间',
    `update_user`      BIGINT       DEFAULT NULL COMMENT '修改人id',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_schedule_seat` (`schedule_id`, `seat_id`),
    KEY `idx_schedule_status` (`schedule_id`, `status`),
    KEY `idx_order_num` (`order_num`),
    KEY `idx_lock_expire` (`status`, `lock_expire_time`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '场次座位表';

-- 已建表的老库执行以下 ALTER 补齐字段（create_user/update_user 如已存在可跳过）：
-- ALTER TABLE schedule_seat
--     ADD COLUMN price DECIMAL(10, 2) NOT NULL DEFAULT 0 COMMENT '场次座位售价快照' AFTER seat_id,
--     ADD COLUMN create_user BIGINT DEFAULT NULL COMMENT '创建人id' AFTER create_time,
--     ADD COLUMN update_user BIGINT DEFAULT NULL COMMENT '修改人id' AFTER update_time;

-- order_id 迁移为 order_num（关联 orders.number）：
-- ALTER TABLE schedule_seat CHANGE COLUMN order_id order_num VARCHAR(32) DEFAULT NULL COMMENT '关联订单号（orders.number）';
-- ALTER TABLE schedule_seat RENAME INDEX idx_order_id TO idx_order_num;

-- 新增锁定人字段（认领订单和取消选座时校验归属）：
-- ALTER TABLE schedule_seat ADD COLUMN lock_user_id BIGINT DEFAULT NULL COMMENT '锁定人用户id（仅锁定状态有值）' AFTER order_num;
