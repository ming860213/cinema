package com.cinema.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商品订单分页查询条件（用户端、管理端共用）
 */
@Data
public class GoodsOrderPageQueryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private int page;

    private int pageSize;

    //订单号
    private String number;

    //订单状态
    private Integer status;

    //下单用户id（用户端强制写入当前登录用户）
    private Long userId;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime beginTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
}
