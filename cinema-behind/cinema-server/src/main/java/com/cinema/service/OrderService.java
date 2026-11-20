package com.cinema.service;

import com.cinema.dto.OrderDTO;
import com.cinema.vo.OrderVO;

public interface OrderService {

    /**
     * 创建订单
     * @param orderDTO
     */
    OrderVO createOrder(OrderDTO orderDTO);
}
