package com.cinema.vo;

import com.cinema.entity.GoodsOrderDetail;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 商品订单详情 / 列表展示
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsOrderVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //订单号
    private String number;

    //订单状态 1待付款 2已支付 3已完成 6已取消 7已退款
    private Integer status;

    //下单用户id
    private Long userId;

    //下单时间
    private LocalDateTime orderTime;

    //支付时间
    private LocalDateTime checkoutTime;

    //支付方式
    private Integer payMethod;

    //支付状态 0未支付 1已支付 2退款
    private Integer payStatus;

    //总金额
    private BigDecimal amount;

    //备注
    private String remark;

    //取消原因
    private String cancelReason;

    //取消时间
    private LocalDateTime cancelTime;

    //订单明细
    private List<GoodsOrderDetail> details;
}
