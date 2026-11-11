package com.cinema.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 电影票订单
 * 一个订单 = 一个排片场次 + N 个座位
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Orders implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单状态
     * 1 待付款  2 已支付  3 已取票  6 已取消  7 已退款
     */
    public static final Integer PENDING_PAYMENT = 1;
    public static final Integer PAID = 2;
    public static final Integer TICKET_COLLECTED = 3;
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

    //订单号（业务唯一，前端展示用）
    private String number;

    //订单状态
    private Integer status;

    //排片场次id（一个订单只绑定一个场次）
    private Long scheduleId;

    //下单用户id
    private Long userId;

    //下单时间
    private LocalDateTime orderTime;

    //支付/结账时间
    private LocalDateTime checkoutTime;

    //取消时间
    private LocalDateTime cancelTime;

    //支付方式 1微信 2支付宝
    private Integer payMethod;

    //支付状态 0未支付 1已支付 2退款
    private Integer payStatus;

    //订单总金额（= 选座数 × 票价）
    private BigDecimal amount;

    //下单时记录的电影名称（冗余快照，防止后续改名）
    private String movieName;

    //下单时记录的开场时间（冗余快照）
    private LocalDateTime beginTime;

    //下单时记录的影厅名称（冗余快照）
    private String hallName;

    //购票人姓名（用户可选填）
    private String userName;

    //购票人手机号（用于接收取票码）
    private String phone;

    //备注
    private String remark;

    //取消原因
    private String cancelReason;

    //取票码（支付成功后生成）
    private String ticketCode;

    private LocalDateTime createTime;    // 创建时间
    private LocalDateTime updateTime;    // 修改时间
}
