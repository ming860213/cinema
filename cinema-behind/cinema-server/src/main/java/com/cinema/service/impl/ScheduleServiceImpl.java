package com.cinema.service.impl;

import com.cinema.dto.ScheduleDTO;
import com.cinema.entity.Schedule;
import com.cinema.mapper.HallMapper;
import com.cinema.mapper.ScheduleMapper;
import com.cinema.service.ScheduleService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private HallMapper hallMapper;

    /**
     * 新增影片
     * @param scheduleDTO
     */
    public void insert(ScheduleDTO scheduleDTO) {
        Schedule schedule = new Schedule();
        BeanUtils.copyProperties(scheduleDTO, schedule);
        //先把影厅进行锁，防止同一时间打入多条请求造成脏数据
        hallMapper.lockById(schedule.getHallId());


    }
}
