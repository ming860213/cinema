package com.cinema.service;

import com.cinema.dto.ScheduleDTO;

public interface ScheduleService {
    /**
     * 新增排片
     * @param scheduleDTO
     */
    void insert(ScheduleDTO scheduleDTO);
}
