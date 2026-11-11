-- 电影票订单表
-- 数据库：cinema_db（application-dev.yml 中配置）

CREATE TABLE IF NOT EXISTS `orders` (
    `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `number`          VARCHAR(32)   NOT NULL COMMENT '订单号（业务唯一）',
    `status`          TINYINT       NOT NULL DEFAULT 1 COMMENT '订单状态：1待付款 2已支付 3已取票 6已取消 7已退款',
    `schedule_id`     BIGINT        NOT NULL COMMENT '排片场次id',
    `user_id`         BIGINT        NOT NULL COMMENT '下单用户id',
    `order_time`      DATETIME      NOT NULL COMMENT '下单时间',
    `checkout_time`   DATETIME           DEFAULT NULL COMMENT '支付时间',
    `cancel_time`     DATETIME           DEFAULT NULL COMMENT '取消时间',
    `pay_method`      TINYINT            DEFAULT NULL COMMENT '支付方式：1微信 2支付宝',
    `pay_status`      TINYINT       NOT NULL DEFAULT 0 COMMENT '支付状态：0未支付 1已支付 2退款',
    `amount`          DECIMAL(8,2)  NOT NULL DEFAULT 0.00 COMMENT '订单总金额',
    `movie_name`      VARCHAR(100)       DEFAULT NULL COMMENT '下单时快照：电影名称',
    `begin_time`      DATETIME           DEFAULT NULL COMMENT '下单时快照：开场时间',
    `hall_name`       VARCHAR(50)        DEFAULT NULL COMMENT '下单时快照：影厅名称',
    `user_name`       VARCHAR(32)        DEFAULT NULL COMMENT '购票人姓名',
    `phone`           VARCHAR(20)        DEFAULT NULL COMMENT '购票人手机号',
    `remark`          VARCHAR(255)       DEFAULT NULL COMMENT '备注',
    `cancel_reason`   VARCHAR(255)       DEFAULT NULL COMMENT '取消原因',
    `ticket_code`     VARCHAR(32)        DEFAULT NULL COMMENT '取票码（支付成功后生成）',
    `create_time`     DATETIME           DEFAULT NULL COMMENT '创建时间',
    `update_time`     DATETIME           DEFAULT NULL COMMENT '修改时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_number` (`number`),
    KEY `idx_user_id` (`user_id`, `order_time`),
    KEY `idx_schedule_id` (`schedule_id`),
    KEY `idx_status_pay` (`status`, `pay_status`),
    KEY `idx_ticket_code` (`ticket_code`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '电影票订单表';
