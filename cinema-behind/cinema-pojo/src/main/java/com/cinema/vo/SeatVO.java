package com.cinema.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 座位返回结构
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SeatVO implements Serializable {

    private static final long serialVersionUID = 1L;

    //主键
    private Long id;

    //所属影厅id
    private Long hallId;

    //影厅名称，联表查询得到
    private String hallName;

    //排号
    private Integer rowNum;

    //列号（座位号）
    private Integer colNum;

    //座位显示名
    private String seatName;

    //座位类型TODO（1 普通座 2 情侣座 3 无障碍座）
    private Integer type;

    //座位类型名称
    private String typeName;

    //状态（0 停用 1 启用）
    private Integer status;

    //最近修改时间
    private LocalDateTime updateTime;
}
