package com.cinema.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 座位
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Seat implements Serializable {

    private static final long serialVersionUID = 1L;

    //主键
    private Long id;

    //所属影厅id
    private Long hallId;

    //排号，从 1 开始
    private Integer rowNum;

    //列号（座位号），从 1 开始
    private Integer colNum;

    //座位显示名，如 3排8座
    private String seatName;

    //座位类型（1 普通座 2 情侣座 3 无障碍座）
    private Integer type;

    //状态（0 停用 1 启用）
    private Integer status;

    private LocalDateTime createTime;    // 创建时间
    private LocalDateTime updateTime;    // 修改时间
    private Long createUser;             // 创建人id
    private Long updateUser;             // 修改人id
}
