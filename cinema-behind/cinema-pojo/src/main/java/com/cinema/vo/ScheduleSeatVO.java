package com.cinema.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 场次座位图返回结构
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleSeatVO implements Serializable {

    private static final long serialVersionUID = 1L;

    //场次座位记录id
    private Long id;

    //座位id
    private Long seatId;

    //排号
    private Integer rowNum;

    //列号（座位号）
    private Integer colNum;

    //座位显示名，如 3排8座
    private String seatName;

    //座位类型（1 普通座 2 情侣座 3 无障碍座）
    private Integer type;

    //座位状态（0 空闲 1 锁定 2 已售）
    private Integer status;
}
