package com.cinema.dto;

import com.cinema.entity.GoodsOrderDetail;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 用户商品下单请求
 */
@Data
public class GoodsOrderDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 下单明细：每项只需传 goodId 或 setmealId 与份数 number，
     * 名称、单价、图片、小计均由服务端按数据库价格重新计算
     */
    private List<GoodsOrderDetail> items;

    //支付方式 1微信 2支付宝
    private Integer payMethod;

    //备注
    private String remark;
}
