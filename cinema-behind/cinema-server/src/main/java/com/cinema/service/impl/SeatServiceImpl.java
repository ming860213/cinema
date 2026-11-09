package com.cinema.service.impl;

import com.cinema.constant.MessageConstant;
import com.cinema.dto.SeatDTO;
import com.cinema.entity.Hall;
import com.cinema.entity.Seat;
import com.cinema.exception.BaseException;
import com.cinema.mapper.HallMapper;
import com.cinema.mapper.SeatMapper;
import com.cinema.service.SeatService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class SeatServiceImpl implements SeatService {
    @Autowired
    private SeatMapper seatMapper;
    @Autowired
    private HallMapper hallMapper;

    /**
     * 新增座位
     * @param seatDTO
     */
    @Transactional
    public void save(SeatDTO seatDTO) {
         Hall hall=hallMapper.getByHallId(seatDTO.getHallId());
         if(hall==null){
             throw new BaseException(MessageConstant.HALL_NOT_FOUND);
         }
         if(seatDTO.getColNum()>hall.getColCount()||seatDTO.getRowNum()>hall.getRowCount()||seatDTO.getColNum()<1||seatDTO.getRowNum()<1){
             throw new BaseException(MessageConstant.SEAT_INSERT_ERROR);
         }
         //TODO 排号不用更改，用sql语句对列进行+1操作，先对排片进行搜索，若有后续排片售出，则抛异常

        //TODO 修改seatName

    }
}
