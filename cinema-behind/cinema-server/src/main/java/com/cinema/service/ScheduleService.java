package com.cinema.service;

import com.cinema.dto.ScheduleDTO;
import com.cinema.dto.ScheduleListDTO;
import com.cinema.dto.SchedulePageQueryDTO;
import com.cinema.entity.Movie;
import com.cinema.result.PageResult;
import com.cinema.vo.ScheduleVO;

import java.util.List;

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

    /**
     * 查询排片详情
     * @param id
     * @return
     */
    ScheduleVO scheduleDetail(Long id);

    /**
     * 修改排片
     * @param scheduleDTO
     */
    void update(ScheduleDTO scheduleDTO);

    /**
     * 删除排片
     * @param ids
     */
    void delete(List<Long> ids);

    /**
     * 取消或恢复影片
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);

    /**
     * 按条件查询排片
     * @param scheduleListDTO
     * @return
     */
    List<ScheduleVO> list(ScheduleListDTO scheduleListDTO);
}
