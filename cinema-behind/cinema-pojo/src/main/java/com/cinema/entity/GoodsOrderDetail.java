package com.cinema.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 商品订单明细（对应 goods_order_detail 表）
 * good_id 与 setmeal_id 二选一
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsOrderDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    //主键
    private Long id;

    //关联 goods_order.id
    private Long orderId;

    //商品id
    private Long goodId;

    //套餐id
    private Long setmealId;

    //名称快照
    private String name;

    //图片快照
    private String image;

    //成交单价快照
    private BigDecimal price;

    //份数（表字段为 number）
    private Integer number;

    //小计 = price × number
    private BigDecimal amount;
}
