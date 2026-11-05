package com.cinema.service;

import com.cinema.dto.HallDTO;
import com.cinema.dto.HallPageQueryDTO;
import com.cinema.result.PageResult;

public interface HallService {
    /**
     * 新增影厅
     * @param hallDTO
     */
    void insertHall(HallDTO hallDTO);

    /**
     * 影厅分页查询
     * @param hallPageQueryDTO
     * @return
     */
    PageResult pageQuery(HallPageQueryDTO hallPageQueryDTO);
}
