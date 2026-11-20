package com.cinema.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cinema.constant.MessageConstant;
import com.cinema.context.BaseContext;
import com.cinema.dto.OrderDTO;
import com.cinema.dto.OrdersPaymentDTO;
import com.cinema.dto.ScheduleSeatDTO;
import com.cinema.entity.Orders;
import com.cinema.entity.ScheduleSeat;
import com.cinema.entity.User;
import com.cinema.exception.BaseException;
import com.cinema.exception.OrderBusinessException;
import com.cinema.mapper.*;
import com.cinema.service.OrderService;
import com.cinema.service.ScheduleSeatService;
import com.cinema.vo.OrderPaymentVO;
import com.cinema.vo.OrderVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    @Autowired
    private SeatMapper seatMapper;
    @Autowired
    private UserMapper userMapper;

    /**
     * 创建订单
     * @param orderDTO
     */
    @Transactional
    public OrderVO createOrder(OrderDTO orderDTO) {
        List<Long>seatIds = orderDTO.getSeatIds();
        Long scheduleId = orderDTO.getScheduleId();
        //生成订单号并插入数据库
        BigDecimal amount=scheduleSeatMapper.sumPrice(seatIds,scheduleId,BaseContext.getCurrentId());
        if(amount==null||amount==BigDecimal.ZERO){
            throw new BaseException("请先选座");
        }
        Orders orders = Orders.builder()
                        .number(geneOrderNumber())
                        .status(Orders.PENDING_PAYMENT)
                        .orderTime(LocalDateTime.now())
                        .scheduleId(orderDTO.getScheduleId())
                        .userId(BaseContext.getCurrentId())
                        .payMethod(orderDTO.getPayMethod())
                        .payStatus(Orders.UN_PAID)
                        .amount(amount)
                        .movieName(scheduleMapper.getMovieNameById(scheduleId))
                        .beginTime(scheduleMapper.getBeginTimeById(scheduleId))
                        .hallName(scheduleMapper.getHallNameById(scheduleId))
                        .userName(orderDTO.getUserName())
                        .phone(orderDTO.getPhone())
                        .remark(orderDTO.getRemark())
                        .build();
        orderMapper.save(orders);
        //订单号写入scheduleSeatMapper
        int row=scheduleSeatMapper.updateOrderNum(orders.getNumber(),scheduleId,seatIds,BaseContext.getCurrentId());
        if(row !=seatIds.size()){
            throw new BaseException(MessageConstant.SEAT_LOCKED);
        }
        //返回订单信息
        OrderVO orderVO = new OrderVO();
        BeanUtils.copyProperties(orders,orderVO);
        List<String>seatNames=seatMapper.getSeatNamesByIds(seatIds);
        orderVO.setSeatNames(seatNames);
        return orderVO;
    }

    /**
     * 订单支付
     * @param ordersPaymentDTO
     * @return
     */
    //TODO
    public OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO) {
        Long userId = BaseContext.getCurrentId();
        User user=userMapper.getById(userId);
        //调用微信支付接口，生成预支付交易单(需要工商户的资质，直接跳过)
        JSONObject jsonObject=new JSONObject();
        if (jsonObject.getString("code") != null && jsonObject.getString("code").equals("ORDERPAID")) {
            throw new OrderBusinessException(MessageConstant.ORDER_PAYED);
        }

        OrderPaymentVO vo = jsonObject.toJavaObject(OrderPaymentVO.class);
        vo.setPackageStr(jsonObject.getString("package"));

        return vo;
    }

    /**
     * 支付成功
     * @param orderNumber
     */
    //TODO
    public void paySuccess(String orderNumber) {
        //取得订单
        Orders orderDb=orderMapper.getByOrderNumber(orderNumber);

        //构造订单(生成取票码)
        Orders orders=Orders.builder()
                     .id(orderDb.getId())
                     .number(orderDb.getNumber())
                     .payStatus(Orders.PAY_SUCCESS)
                     .ticketCode(geneOrderNumber())
                     .checkoutTime(LocalDateTime.now())
                     .build();
        //更新订单
        orderMapper.update(orders);
        Map map=new HashMap();
        map.put("type",1);//下单提醒
        map.put("orderId",orderDb.getId());
        map.put("content","订单号:"+orderDb.getNumber());
        String json = JSON.toJSONString(map);
    }

    /**
     * 查询订单详情
     * @param id
     * @return
     */
    public OrderVO getOrderDetail(Long id) {
        //获取订单
        Orders orders=orderMapper.getById(id);
        if(orders==null){
            throw new BaseException(MessageConstant.ORDER_NOT_FOUND);
        }
        OrderVO orderVO=new OrderVO();
        BeanUtils.copyProperties(orders,orderVO);
        //获取同一订单号的座位名
        List<String> seatNames = scheduleSeatMapper.getSeatNamesByOrderNum(orders.getNumber());
        orderVO.setSeatNames(seatNames);
        return orderVO;
    }

    /**
     * 取消订单
     * @param id
     */
    public void userCancelOrder(Long id) {

    }

    //时间戳生成订单号
    private String geneOrderNumber(){
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                +String.format("%04d",new Random().nextInt(10000));
    }
}
