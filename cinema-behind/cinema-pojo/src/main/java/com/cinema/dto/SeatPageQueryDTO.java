package com.cinema.dto;

import lombok.Data;

@Data
public class SeatPageQueryDTO {
    private int page;

    private int pageSize;

    private Long hallId;

    private Integer status;

    private Integer rowNum;

    private Integer type;

}
