package com.cinema.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品订单（对应 goods_order 表）
 * 一个订单 = N 条商品/套餐明细
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单状态
     * 1 待付款  2 已支付  3 已完成  6 已取消  7 已退款
     */
    public static final Integer PENDING_PAYMENT = 1;
    public static final Integer PAID = 2;
    public static final Integer FINISHED = 3;
    public static final Integer CANCELLED = 6;
    public static final Integer REFUNDED = 7;

    /**
     * 支付状态 0未支付 1已支付 2退款
     */
    public static final Integer UN_PAID = 0;
    public static final Integer PAY_SUCCESS = 1;
    public static final Integer PAY_REFUND = 2;

    //主键
    private Long id;

    //订单号（业务唯一）
    private String number;

    //订单状态
    private Integer status;

    //下单用户id
    private Long userId;

    //下单时间
    private LocalDateTime orderTime;

    //支付时间
    private LocalDateTime checkoutTime;

    //支付方式 1微信 2支付宝
    private Integer payMethod;

    //支付状态 0未支付 1已支付 2退款
    private Integer payStatus;

    //订单总金额（明细小计之和）
    private BigDecimal amount;

    //备注
    private String remark;

    //取消原因
    private String cancelReason;

    //取消时间
    private LocalDateTime cancelTime;
}
