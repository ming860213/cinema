package com.cinema.service.impl;

import com.cinema.constant.MessageConstant;
import com.cinema.constant.StatusConstant;
import com.cinema.constant.TypeConstant;
import com.cinema.context.BaseContext;
import com.cinema.dto.HallDTO;
import com.cinema.dto.HallPageQueryDTO;
import com.cinema.entity.Hall;
import com.cinema.entity.Schedule;
import com.cinema.entity.Seat;
import com.cinema.exception.BaseException;
import com.cinema.mapper.HallMapper;
import com.cinema.mapper.SeatMapper;
import com.cinema.result.PageResult;
import com.cinema.service.HallService;
import com.cinema.vo.HallVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class HallServiceImpl implements HallService {
    @Autowired
    private HallMapper hallMapper;

    @Autowired
    private SeatMapper seatMapper;

    /**
     * 新增影厅（同时生成座位）
     * @param hallDTO
     */
    @Transactional
    public void insertHall(HallDTO hallDTO) {
        Hall hall = new Hall();
        BeanUtils.copyProperties(hallDTO, hall);
        hallMapper.insert(hall);

        // 按 排数 × 每排座位数 批量生成座位
        List<Seat> seats = getSeats(hall);
        seatMapper.insertBatch(seats);
    }

    /**
     *
     * @param hallPageQueryDTO
     * @return
     */
    public PageResult pageQuery(HallPageQueryDTO hallPageQueryDTO) {
        PageHelper.startPage(hallPageQueryDTO.getPage(),hallPageQueryDTO.getPageSize());
        Page<HallVO>page=hallMapper.pageQuery(hallPageQueryDTO);
        return new PageResult(page.getTotal(),page.getResult());
    }

    /**
     * 查询影厅详情
     * @param id
     * @return
     */
    public HallVO getHallVO(Long id) {
        HallVO hallVO = new HallVO();
        Hall hall=hallMapper.getById(id);
        if(hall==null){
            throw new BaseException(MessageConstant.HALL_NOT_FOUND);
        }
        BeanUtils.copyProperties(hall,hallVO);
        return hallVO;
    }

    /**
     * 修改影厅
     * @param hallDTO
     */
    @Transactional
    public void update(HallDTO hallDTO) {
        Hall hall = new Hall();
        BeanUtils.copyProperties(hallDTO, hall);
        Hall beforeHall=hallMapper.getById(hall.getId());
        //通过排片表与现在时间进行搜索，如果存在数据，则保持座位表不变（end_time>now and status==1）
        Schedule schedule=scheduleMapper.getIfScheduled(hall.getId(),LocalDateTime.now());
        if(schedule !=null){
        throw new BaseException(MessageConstant.HALL_MOVIE_ON_SCHEDULED);
        }
        hallMapper.update(hall);
        seatMapper.deleteByHallId(hall.getId());
        List<Seat> seats = getSeats(hall);
        seatMapper.insertBatch(seats);
    }

    /**
     * 批量删除影厅
     * @param ids
     */
    @Transactional
    public void deleteHalls(List<Long> ids) {
        List<Schedule>schedules=scheduleMapper.getByIds(ids);
        if(!schedules.isEmpty()){
            throw new BaseException(MessageConstant.HALL_MOVIE_ON_SCHEDULED);
        }
        hallMapper.deleteBatch(ids);
        for (Long id:ids){
            seatMapper.deleteByHallId(id);
        }
    }

    /**
     * 创建座位与影厅的关系
     * @param hall
     * @return
     */
    private List<Seat> getSeats(Hall hall){
        LocalDateTime now = LocalDateTime.now();
        Long currentId = BaseContext.getCurrentId();
        List<Seat> seats = new ArrayList<>();
        Integer rowCount = hall.getRowCount();
        Integer colCount = hall.getColCount();
        Long hallId = hall.getId();
        for (int row = 1; row <= rowCount; row++) {
            for (int col = 1; col <= colCount; col++) {
                Seat seat = Seat.builder()
                        .hallId(hallId)
                        .rowNum(row)
                        .colNum(col)
                        .seatName(row + "排" + col + "座")
                        .type(TypeConstant.NORMAL)          // 普通座
                        .status(StatusConstant.ENABLE)        // 启用
                        .createUser(currentId)
                        .updateUser(currentId)
                        .createTime(now)
                        .updateTime(now)
                        .build();
                seats.add(seat);
            }
        }
        return seats;
    }
}
