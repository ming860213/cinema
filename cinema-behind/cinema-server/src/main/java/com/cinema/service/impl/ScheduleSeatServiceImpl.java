package com.cinema.service.impl;

import com.cinema.constant.MessageConstant;
import com.cinema.context.BaseContext;
import com.cinema.dto.ScheduleSeatDTO;
import com.cinema.entity.Schedule;
import com.cinema.entity.ScheduleSeat;
import com.cinema.entity.Seat;
import com.cinema.exception.BaseException;
import com.cinema.mapper.ScheduleMapper;
import com.cinema.mapper.ScheduleSeatMapper;
import com.cinema.mapper.SeatMapper;
import com.cinema.service.ScheduleSeatService;
import com.cinema.vo.ScheduleSeatVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class ScheduleSeatServiceImpl implements ScheduleSeatService {

    //锁座超时时长（分钟），超时由定时任务 releaseExpired 释放
    private static final int LOCK_EXPIRE_MINUTES = 15;

    @Autowired
    private ScheduleSeatMapper scheduleSeatMapper;
    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private SeatMapper seatMapper;

    /**
     * 查询场次座位图
     */
    public List<ScheduleSeatVO> listByScheduleId(Long scheduleId) {
        return scheduleSeatMapper.listByScheduleId(scheduleId);
    }

    /**
     * 锁定座位：逐个条件更新，任一座位没抢到则整体回滚
     */
    @Transactional
    public LocalDateTime lock(ScheduleSeatDTO scheduleSeatDTO) {
        Long scheduleId = scheduleSeatDTO.getScheduleId();
        List<Long> seatIds = scheduleSeatDTO.getSeatIds();
        if (scheduleId == null || seatIds == null || seatIds.isEmpty()) {
            throw new BaseException(MessageConstant.PARAM_ERROR);
        }

        //场次必须存在、正常且未开场
        Schedule schedule = scheduleMapper.getById(scheduleId);
        if (schedule == null || schedule.getStatus() != 1) {
            throw new BaseException(MessageConstant.SCHEDULE_NOT_FOUND);
        }
        if (!schedule.getBeginTime().isAfter(LocalDateTime.now())) {
            throw new BaseException(MessageConstant.SCHEDULE_STARTED);
        }

        //预锁定，订单创建后再关联 orderNum；lockUserId 记录锁定人，认领和取消选座时校验
        LocalDateTime lockExpireTime = LocalDateTime.now().plusMinutes(LOCK_EXPIRE_MINUTES);
        Long currentUserId = BaseContext.getCurrentId();
        for (Long seatId : seatIds) {
            int rows = scheduleSeatMapper.lockSeat(scheduleId, seatId, null, lockExpireTime, currentUserId);
            if (rows != 1) {
                //座位被并发抢占或已锁定/已售，抛异常回滚本次已锁的座位
                throw new BaseException(MessageConstant.SEAT_LOCKED);
            }
        }
        return lockExpireTime;
    }

    /**
     * 释放座位：有 orderNum 按订单释放，否则按取消选座释放预锁定座位
     */
    public void release(ScheduleSeatDTO scheduleSeatDTO) {
        if (scheduleSeatDTO.getOrderNum() != null) {
            scheduleSeatMapper.releaseByOrderNum(scheduleSeatDTO.getOrderNum());
            return;
        }
        if (scheduleSeatDTO.getScheduleId() == null
                || scheduleSeatDTO.getSeatIds() == null
                || scheduleSeatDTO.getSeatIds().isEmpty()) {
            throw new BaseException(MessageConstant.PARAM_ERROR);
        }
        scheduleSeatMapper.releaseByScheduleAndSeats(scheduleSeatDTO.getScheduleId(), scheduleSeatDTO.getSeatIds(), BaseContext.getCurrentId());
    }

    /**
     * 标记已售：只处理锁定中的座位，影响行数为 0 说明订单状态异常
     */
    public void markSold(String orderNum) {
        if (orderNum == null) {
            throw new BaseException(MessageConstant.PARAM_ERROR);
        }
        int rows = scheduleSeatMapper.markSoldByOrderNum(orderNum);
        if (rows <= 0) {
            throw new BaseException(MessageConstant.SEAT_LOCK_NOT_FOUND);
        }
    }

    /**
     * 修改座位价钱
     * @param price
     * @param scheduleId
     * @param seatId
     */
    public void updatePrice(BigDecimal price, Long scheduleId, Long seatId) {
        Seat seat=seatMapper.getById(seatId);
        if(seat==null){
            throw new BaseException(MessageConstant.SEAT_NOT_FOUND);
        }
        ScheduleSeat scheduleSeat=ScheduleSeat.builder()
                                  .seatId(seatId)
                                  .scheduleId(scheduleId)
                                  .price(price)
                                  .build();
        ScheduleSeat scheduleSeatDb =scheduleSeatMapper.getByScheIdAndSeatId(scheduleId,seatId);
        if(scheduleSeatDb==null){
            throw new BaseException(MessageConstant.SCHEDULE_SEAT_NOT_FOUND);
        }
        scheduleSeatMapper.updatePrice(scheduleSeat);
    }
}
