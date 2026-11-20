package com.cinema.service;

import com.cinema.dto.OrderDTO;
import com.cinema.dto.OrdersPaymentDTO;
import com.cinema.vo.OrderPaymentVO;
import com.cinema.vo.OrderVO;

public interface OrderService {

    /**
     * 创建订单
     * @param orderDTO
     */
    OrderVO createOrder(OrderDTO orderDTO);

    /**
     * 订单支付
     * @param ordersPaymentDTO
     * @return
     */
    OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO);

    /**
     * 支付成功
     * @param orderNumber
     */
    void paySuccess(String orderNumber);

    /**
     * 查询订单详情
     * @param id
     * @return
     */
    OrderVO getOrderDetail(Long id);

    /**
     * 取消订单
     * @param id
     */
    void userCancelOrder(Long id);
}
