package com.cinema.service;

import com.cinema.dto.SeatDTO;

public interface SeatService {

    /**
     * 新增座位
     * @param seatDTO
     */
    void save(SeatDTO seatDTO);
}
