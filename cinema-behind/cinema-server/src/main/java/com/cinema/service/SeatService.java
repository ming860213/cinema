package com.cinema.service;

import com.cinema.dto.SeatDTO;
import com.cinema.dto.SeatPageQueryDTO;
import com.cinema.result.PageResult;

public interface SeatService {

    /**
     * 新增座位
     * @param seatDTO
     */
    void save(SeatDTO seatDTO);

    /**
     * 座位分页查询
     * @param seatPageQueryDTO
     * @return
     */
    PageResult pageQuery(SeatPageQueryDTO seatPageQueryDTO);
}
