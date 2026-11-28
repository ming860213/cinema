package com.cinema.service;

import com.cinema.dto.GoodsOrderDTO;
import com.cinema.dto.GoodsOrderPageQueryDTO;
import com.cinema.dto.OrdersPaymentDTO;
import com.cinema.result.PageResult;
import com.cinema.vo.GoodsOrderVO;
import com.cinema.vo.OrderPaymentVO;

public interface GoodsOrderService {

    /**
     * 创建商品订单
     * @param goodsOrderDTO
     * @return
     */
    GoodsOrderVO create(GoodsOrderDTO goodsOrderDTO);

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
     * 查询订单详情（校验归属）
     * @param id
     * @return
     */
    GoodsOrderVO getDetail(Long id);

    /**
     * 用户取消订单
     * @param id
     */
    void cancel(Long id);

    /**
     * 用户订单分页查询
     * @param page
     * @param pageSize
     * @param status
     * @return
     */
    PageResult page(int page, int pageSize, Integer status);

    /**
     * 管理端订单分页查询
     * @param goodsOrderPageQueryDTO
     * @return
     */
    PageResult adminPage(GoodsOrderPageQueryDTO goodsOrderPageQueryDTO);

    /**
     * 管理端更新订单状态（完成/取消）
     * @param id
     * @param status
     */
    void updateStatus(Long id, Integer status);
}
