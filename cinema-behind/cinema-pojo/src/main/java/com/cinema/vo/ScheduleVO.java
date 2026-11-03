package com.cinema.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 排片返回结构
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleVO implements Serializable {

    private static final long serialVersionUID = 1L;

    //主键
    private Long id;

    //电影id
    private Long movieId;

    //影片名称，联表查询得到
    private String movieName;

    //影片海报，联表查询得到
    private String movieImg;

    //影厅id
    private Long hallId;

    //影厅名称，联表查询得到
    private String hallName;

    //开场时间
    private LocalDateTime beginTime;

    //散场时间
    private LocalDateTime endTime;

    //本场基础票价
    private BigDecimal basePrice;

    //语言版本（国语/英语/IMAX等）
    private String language;

    //状态（0 取消 1 正常）
    private Integer status;

    //最近修改时间
    private LocalDateTime updateTime;
}
