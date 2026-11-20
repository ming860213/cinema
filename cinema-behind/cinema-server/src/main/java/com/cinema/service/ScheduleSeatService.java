package com.cinema.service;

import com.cinema.dto.ScheduleSeatDTO;
import com.cinema.vo.ScheduleSeatVO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface ScheduleSeatService {

    /**
     * 查询场次座位图
     * @param scheduleId 场次id
     * @return 场次座位列表
     */
    List<ScheduleSeatVO> listByScheduleId(Long scheduleId);

    /**
     * 锁定座位（用户确认选座）
     * @param scheduleSeatDTO 场次id + 座位id集合
     * @return 锁定超时时间
     */
    LocalDateTime lock(ScheduleSeatDTO scheduleSeatDTO);

    /**
     * 释放座位
     * orderId 不为空：按订单释放（取消订单 / 支付超时）
     * orderId 为空：取消选座，释放未关联订单的预锁定座位
     * @param scheduleSeatDTO
     */
    void release(ScheduleSeatDTO scheduleSeatDTO);

    /**
     * 按订单将锁定座位标记为已售（支付成功）
     * @param orderNum
     */
    void markSold(String orderNum);

    /**
     * 修改座位价钱
     * @param price
     * @param scheduleId
     * @param seatId
     */
    void updatePrice(BigDecimal price, Long scheduleId, Long seatId);
}
