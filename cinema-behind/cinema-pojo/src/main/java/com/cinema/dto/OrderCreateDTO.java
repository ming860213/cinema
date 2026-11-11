package com.cinema.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 用户下单请求
 */
@Data
public class OrderCreateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    //排片场次id
    private Long scheduleId;

    //选中的座位id列表
    private List<Long> seatIds;

    //支付方式 1微信 2支付宝
    private Integer payMethod;

    //购票人姓名
    private String userName;

    //购票人手机号
    private String phone;

    //备注
    private String remark;
}
