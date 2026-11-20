package com.cinema.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 场次座位（排片 × 座位的库存记录）
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleSeat implements Serializable {

    private static final long serialVersionUID = 1L;

    //主键
    private Long id;

    //场次id
    private Long scheduleId;

    //座位id
    private Long seatId;
    //座位价钱
    private BigDecimal price;

    //状态（0 空闲 1 锁定 2 已售）
    private Integer status;

    //关联订单号，锁定或售出后写入
    private String orderNum;

    //锁定人用户id（仅锁定状态有值，认领订单和取消选座时校验归属）
    private Long lockUserId;

    //锁定超时时间，用于未支付自动释放
    private LocalDateTime lockExpireTime;

    private LocalDateTime createTime;    // 创建时间
    private LocalDateTime updateTime;    // 修改时间
}
