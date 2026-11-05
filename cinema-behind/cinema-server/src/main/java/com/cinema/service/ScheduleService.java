package com.cinema.service;

import com.cinema.dto.ScheduleDTO;
import com.cinema.entity.Movie;

public interface ScheduleService {
    /**
     * 新增排片
     * @param scheduleDTO
     */
    void insert(ScheduleDTO scheduleDTO);


}
