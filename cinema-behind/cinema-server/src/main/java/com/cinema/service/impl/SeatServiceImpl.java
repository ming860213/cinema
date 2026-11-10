package com.cinema.service.impl;

import com.cinema.constant.MessageConstant;
import com.cinema.constant.TypeConstant;
import com.cinema.dto.ScheduleSeatDTO;
import com.cinema.dto.SeatDTO;
import com.cinema.dto.SeatPageQueryDTO;
import com.cinema.entity.Hall;
import com.cinema.entity.ScheduleSeat;
import com.cinema.entity.Seat;
import com.cinema.exception.BaseException;
import com.cinema.mapper.HallMapper;
import com.cinema.mapper.ScheduleMapper;
import com.cinema.mapper.ScheduleSeatMapper;
import com.cinema.mapper.SeatMapper;
import com.cinema.result.PageResult;
import com.cinema.service.SeatService;
import com.cinema.vo.SeatVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class SeatServiceImpl implements SeatService {
    @Autowired
    private SeatMapper seatMapper;
    @Autowired
    private HallMapper hallMapper;
    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private ScheduleSeatMapper scheduleSeatMapper;

    /**
     * 新增座位
     * @param seatDTO
     */
    @Transactional
    public void save(SeatDTO seatDTO) {
         Hall hall=hallMapper.getByHallId(seatDTO.getHallId());
         //进行锁处理
         hallMapper.lockById(seatDTO.getHallId());
         Seat seat=new Seat();
         BeanUtils.copyProperties(seatDTO,seat);
         if(hall==null){
             throw new BaseException(MessageConstant.HALL_NOT_FOUND);
         }
         if(seatDTO.getColNum()>hall.getColCount()||seatDTO.getRowNum()>hall.getRowCount()||seatDTO.getColNum()<1||seatDTO.getRowNum()<1){
             throw new BaseException(MessageConstant.SEAT_INSERT_ERROR);
         }
         //排号不用更改，用sql语句对列进行+1操作，先对排片进行搜索，若有后续排片售出，则抛异常
        int count = scheduleSeatMapper.countSoldByHallFuture(seatDTO.getHallId());
         if(count>0){
             throw new BaseException(MessageConstant.HALL_MOVIE_ON_SALE);
         }
        seatMapper.shiftSeat(seatDTO.getHallId(),seatDTO.getColNum(),seatDTO.getRowNum());
        //插入新座位
         seatMapper.insert(seat);
         //重算座位名字
         seatMapper.refreshSeatName(seatDTO.getHallId(),seatDTO.getRowNum());
         //影厅列数+1
         hallMapper.increaseCol(seatDTO.getHallId());
    }

    /**
     * 座位分页查询
     * @param seatPageQueryDTO
     * @return
     */
    public PageResult pageQuery(SeatPageQueryDTO seatPageQueryDTO) {
        PageHelper.startPage(seatPageQueryDTO.getPage(), seatPageQueryDTO.getPageSize());
        Page<SeatVO>page=seatMapper.pageQuery(seatPageQueryDTO);
        return new PageResult(page.getTotal(),page.getResult());
    }

    /**
     * 按影厅查询
     * @param hallId
     * @return
     */
    public List<SeatVO> list(Long hallId) {
        Hall hall = hallMapper.getById(hallId);
        if(hall==null){
            throw new BaseException(MessageConstant.HALL_NOT_FOUND);
        }
        List<SeatVO>seatVOList=seatMapper.list(hallId);
        if(seatVOList.isEmpty()){
            throw new BaseException(MessageConstant.SEAT_NOT_FOUND);
        }
        for(SeatVO sv:seatVOList){
            if(sv.getType().equals(TypeConstant.NORMAL)){
                sv.setTypeName(TypeConstant.NORMAL_SEAT);
            }
            else if(sv.getType().equals(TypeConstant.VIP)){
                sv.setTypeName(TypeConstant.VIP_SEAT);
            }
            else if(sv.getType().equals(TypeConstant.GREATER)){
                sv.setTypeName(TypeConstant.GREATER_SEAT);
            }
        }
        return seatVOList;
    }

    /**
     * 查询座位详情
     * @param id
     * @return
     */
    public SeatVO getSeatById(Long id) {
        Seat seat=seatMapper.getById(id);
        if(seat==null){
            throw new BaseException(MessageConstant.SEAT_NOT_FOUND);
        }

        SeatVO seatVO=seatMapper.getVOById(id);
        if(seat.getType().equals(TypeConstant.NORMAL)){
            seatVO.setTypeName(TypeConstant.NORMAL_SEAT);
        }
        else if(seat.getType().equals(TypeConstant.VIP)){
            seatVO.setTypeName(TypeConstant.VIP_SEAT);
        }
        else if(seat.getType().equals(TypeConstant.GREATER)){
            seatVO.setTypeName(TypeConstant.GREATER_SEAT);
        }
        return seatVO;
    }

    /**
     * 修改座位
     * @param seatDTO
     */
    public void update(SeatDTO seatDTO) {
        Seat oldSeat=seatMapper.getById(seatDTO.getId());
        //检查座位是否存在
        if(oldSeat==null){
            throw new BaseException(MessageConstant.SEAT_NOT_FOUND);
        }
        Seat seat=new Seat();
        BeanUtils.copyProperties(seatDTO,seat);
        Hall hall=hallMapper.getByHallId(seat.getHallId());
        //检查座位信息是否有误
        if(seat.getColNum()>hall.getColCount()||seat.getRowNum()>hall.getRowCount()||seat.getColNum()<1||seat.getRowNum()<1){
            throw new BaseException(MessageConstant.SEAT_INSERT_ERROR);
        }
        int count=scheduleSeatMapper.countBySeatIdFuture(seatDTO.getId());
        //检查座位是否售出
        if(count>0){
            throw new BaseException(MessageConstant.SEAT_ON_SALE);
        }
        //检查修改的座位是否占用其他座位
        int exist = seatMapper.ifExist(seat);
        if(exist>0){
            throw new BaseException(MessageConstant.SEAT_UPDATE_ERROR);
        }
        //修改座位
        seatMapper.update(seat);

    }
}
