package com.cinema.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 影厅返回结构
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HallVO implements Serializable {

    private static final long serialVersionUID = 1L;

    //主键
    private Long id;

    //影厅名称
    private String name;

    //影厅类型（1 普通厅 2 IMAX厅 3 杜比厅）
    private Integer type;

    //影厅类型名称，由枚举翻译得到
    private String typeName;

    //排数
    private Integer rowCount;

    //每排座位数
    private Integer colCount;

    //总座位数（rowCount * colCount）
    private Integer seatCount;

    //状态（0 停用 1 启用）
    private Integer status;

    //最近修改时间
    private LocalDateTime updateTime;
}
