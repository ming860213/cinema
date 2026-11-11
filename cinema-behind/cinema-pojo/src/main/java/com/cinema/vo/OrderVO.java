package com.cinema.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单详情 / 列表展示
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //订单号
    private String number;

    //订单状态 1待付款 2已支付 3已取票 6已取消 7已退款
    private Integer status;

    //排片场次id
    private Long scheduleId;

    //下单用户id
    private Long userId;

    //下单时间
    private LocalDateTime orderTime;

    //支付时间
    private LocalDateTime checkoutTime;

    //取消时间
    private LocalDateTime cancelTime;

    //支付方式
    private Integer payMethod;

    //支付状态 0未支付 1已支付 2退款
    private Integer payStatus;

    //总金额
    private BigDecimal amount;

    //冗余快照：电影名称（来自 Orders.movieName）
    private String movieName;

    //冗余快照：开场时间
    private LocalDateTime beginTime;

    //冗余快照：影厅名称
    private String hallName;

    //购票人姓名
    private String userName;

    //购票人手机号
    private String phone;

    //备注
    private String remark;

    //取消原因
    private String cancelReason;

    //取票码
    private String ticketCode;

    /**
     * 联表补充：座位号列表（如 ["5排6座","5排7座"]）
     * 不来自 Orders 表，由 Service 通过 schedule_seat 联查后 set
     */
    private List<String> seatNames;
}
