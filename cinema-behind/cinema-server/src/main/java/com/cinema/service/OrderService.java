package com.cinema.service;

import com.cinema.dto.OrderDTO;

public interface OrderService {

    /**
     * 创建订单
     * @param orderDTO
     */
    void createOrder(OrderDTO orderDTO);
}
