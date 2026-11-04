package com.cinema.service;

import com.cinema.dto.HallDTO;

public interface HallService {
    /**
     * 新增影厅
     * @param hallDTO
     */
    void insertHall(HallDTO hallDTO);
}
