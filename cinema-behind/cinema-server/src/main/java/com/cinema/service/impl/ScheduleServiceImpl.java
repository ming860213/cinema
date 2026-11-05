package com.cinema.service.impl;

import com.cinema.constant.MessageConstant;
import com.cinema.constant.StatusConstant;
import com.cinema.dto.ScheduleDTO;
import com.cinema.entity.Hall;
import com.cinema.entity.Movie;
import com.cinema.entity.Schedule;
import com.cinema.exception.BaseException;
import com.cinema.exception.ScheduleConflictException;
import com.cinema.mapper.HallMapper;
import com.cinema.mapper.MovieMapper;
import com.cinema.mapper.ScheduleMapper;
import com.cinema.mapper.ScheduleSeatMapper;
import com.cinema.service.ScheduleService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private HallMapper hallMapper;
    @Autowired
    private MovieMapper movieMapper;
    @Autowired
    private ScheduleSeatMapper scheduleSeatMapper;

    /**
     * 新增影片
     * @param scheduleDTO
     */
    @Transactional
    public void insert(ScheduleDTO scheduleDTO) {
        Schedule schedule = new Schedule();
        BeanUtils.copyProperties(scheduleDTO, schedule);
        //先把影厅进行锁，防止同一时间打入多条请求造成脏数据
        Hall hall=hallMapper.lockById(schedule.getHallId());
        if(hall==null||!hall.getStatus().equals(StatusConstant.ENABLE)){
            throw new BaseException(MessageConstant.HALL_NOT_FOUND);
        }
        //进行开始和结束的时间构建
        Movie movie=movieMapper.getMovieById(schedule.getMovieId());
        LocalDateTime begin=schedule.getBeginTime();
        LocalDateTime end=schedule.getEndTime();
        //进行矛盾检查()
        int count=scheduleMapper.countConflict(schedule,begin,end,null);
        if(count>0){
            throw new ScheduleConflictException(MessageConstant.SCHEDULE_TIME_CONFLICT);
        }
        scheduleMapper.insert(schedule);
        scheduleSeatMapper.insertByHallId(hall.getId(),schedule.getId());
    }
}
