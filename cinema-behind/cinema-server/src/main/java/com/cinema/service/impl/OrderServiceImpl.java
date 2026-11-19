package com.cinema.service.impl;

import com.cinema.context.BaseContext;
import com.cinema.dto.OrderDTO;
import com.cinema.dto.ScheduleSeatDTO;
import com.cinema.entity.Orders;
import com.cinema.entity.ScheduleSeat;
import com.cinema.mapper.OrderMapper;
import com.cinema.mapper.ScheduleSeatMapper;
import com.cinema.service.OrderService;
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
    /**
     * 创建订单
     * @param orderDTO
     */
    @Transactional
    public void createOrder(OrderDTO orderDTO) {
        //查询座位是否预锁定，无则进行锁定操作
        int count=scheduleSeatMapper.countIfNotSoldBySeatIds(orderDTO.getSeatIds(),orderDTO.getScheduleId());
        if(count>0){
            List<Long> seatIds = orderDTO.getSeatIds();
            for(Long seatId:seatIds){
                scheduleSeatMapper.lockSeat(orderDTO.getScheduleId(),seatId,null, LocalDateTime.now());
            }
        }
        //生成订单号
        Orders orders = Orders.builder()
                        .number(geneOrderNumber())
                        .status(Orders.PENDING_PAYMENT)
                        .orderTime(LocalDateTime.now())
                        .scheduleId(orderDTO.getScheduleId())
                        .userId(BaseContext.getCurrentId())
                        .payMethod(orderDTO.getPayMethod())
                        .payStatus(Orders.UN_PAID)
                        //TODO座位*金额
                        .amount(0)
                        //TODO
                        .movieName().build();

        orderMapper.save(orders);
        Long orderId = orders.getId();
        //订单号写入scheduleSeatMapper

        //返回订单信息
    }

    //时间戳生成订单号
    private String geneOrderNumber(){
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                +String.format("%04d",new Random().nextInt(10000));
    }
}
