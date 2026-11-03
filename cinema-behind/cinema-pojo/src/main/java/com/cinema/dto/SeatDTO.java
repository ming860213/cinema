package com.cinema.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 座位新增 / 修改请求参数
 */
@Data
public class SeatDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    //主键，修改时必传
    private Long id;

    //所属影厅id
    private Long hallId;

    //排号，从 1 开始
    private Integer rowNum;

    //列号（座位号），从 1 开始
    private Integer colNum;

    //座位显示名，不传由服务端生成
    private String seatName;

    //座位类型（1 普通座 2 情侣座 3 无障碍座）
    private Integer type;

    //状态（0 停用 1 启用）
    private Integer status;
}
