package com.cinema.service.impl;

import com.cinema.context.BaseContext;
import com.cinema.dto.OrderDTO;
import com.cinema.dto.ScheduleSeatDTO;
import com.cinema.entity.Orders;
import com.cinema.entity.ScheduleSeat;
import com.cinema.mapper.OrderMapper;
import com.cinema.mapper.ScheduleMapper;
import com.cinema.mapper.ScheduleSeatMapper;
import com.cinema.service.OrderService;
import com.cinema.service.ScheduleSeatService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private ScheduleSeatMapper scheduleSeatMapper;
    @Autowired
    private ScheduleMapper scheduleMapper;

    /**
     * 创建订单
     * @param orderDTO
     */
    @Transactional
    public void createOrder(OrderDTO orderDTO) {
        List<Long>seatIds = orderDTO.getSeatIds();
        Long scheduleId = orderDTO.getScheduleId();
        //生成订单号并插入数据库
        Orders orders = Orders.builder()
                        .number(geneOrderNumber())
                        .status(Orders.PENDING_PAYMENT)
                        .orderTime(LocalDateTime.now())
                        .scheduleId(orderDTO.getScheduleId())
                        .userId(BaseContext.getCurrentId())
                        .payMethod(orderDTO.getPayMethod())
                        .payStatus(Orders.UN_PAID)
                        .amount(scheduleSeatMapper.sumPrice(seatIds,scheduleId))
                        .movieName(scheduleMapper.getMovieNameById(scheduleId))
                        .beginTime(scheduleMapper.getBeginTimeById(scheduleId))
                        .hallName(scheduleMapper.getHallNameById(scheduleId))
                        .userName(orderDTO.getUserName())
                        .phone(orderDTO.getPhone())
                        .remark(orderDTO.getRemark())
                        .build();
        orderMapper.save(orders);
        //订单号写入scheduleSeatMapper
        scheduleSeatMapper.updateOrderNum(orders.getNumber(),scheduleId,seatIds);
        //返回订单信息
    }

    //时间戳生成订单号
    private String geneOrderNumber(){
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                +String.format("%04d",new Random().nextInt(10000));
    }
}
