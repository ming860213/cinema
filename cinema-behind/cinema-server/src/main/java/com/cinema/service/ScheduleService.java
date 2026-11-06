package com.cinema.service;

import com.cinema.dto.ScheduleDTO;
import com.cinema.dto.SchedulePageQueryDTO;
import com.cinema.entity.Movie;
import com.cinema.result.PageResult;

public interface ScheduleService {
    /**
     * 新增排片
     * @param scheduleDTO
     */
    void insert(ScheduleDTO scheduleDTO);


    /**
     * 排片分页查询
     * @param schedulePageQueryDTO
     * @return
     */
    PageResult pageQuery(SchedulePageQueryDTO schedulePageQueryDTO);
}
