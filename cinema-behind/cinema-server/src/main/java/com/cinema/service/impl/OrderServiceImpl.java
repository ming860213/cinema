package com.cinema.service.impl;

import com.cinema.dto.OrderDTO;
import com.cinema.dto.ScheduleSeatDTO;
import com.cinema.entity.ScheduleSeat;
import com.cinema.mapper.OrderMapper;
import com.cinema.mapper.ScheduleSeatMapper;
import com.cinema.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private ScheduleSeatMapper scheduleSeatMapper;
    /**
     * 创建订单
     * @param orderDTO
     */
    public void createOrder(OrderDTO orderDTO) {
        //查询座位是否预锁定，无则进行锁定操作
        int count=scheduleSeatMapper.countIfNotSoldBySeatIds(orderDTO.getSeatIds(),orderDTO.getScheduleId());
        if(count>0){
            List<Long> seatIds = orderDTO.getSeatIds();
            for(Long seatId:seatIds){
                scheduleSeatMapper.lockSeat(orderDTO.getScheduleId(),seatId,null, LocalDateTime.now());
            }

        }
        //写入数据库生成订单号

        //订单号写入scheduleSeatMapper

        //返回订单信息
    }
}
