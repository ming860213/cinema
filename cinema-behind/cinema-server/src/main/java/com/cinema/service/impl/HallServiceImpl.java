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
import com.cinema.mapper.ScheduleMapper;
import com.cinema.mapper.ScheduleSeatMapper;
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
    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private ScheduleSeatMapper scheduleSeatMapper;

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
        //通过排片表与现在时间进行搜索，如果存在数据，则保持座位表不变（end_time>now and status==1）TODO 改成count
        int count=scheduleMapper.getIfScheduled(hall.getId());
        if(count>0){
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
        int count=scheduleMapper.getCountByIds(ids);
        if(count>0){
            throw new BaseException(MessageConstant.HALL_MOVIE_ON_SCHEDULED);
        }
        List<Long>seatIds=seatMapper.getIdsByHallIds(ids);
        if(seatIds.isEmpty()){
            throw new BaseException(MessageConstant.SEAT_NOT_FOUND);
        }
        scheduleSeatMapper.deleteBatchBySeatIds(seatIds);
        seatMapper.deleteByHallIds(ids);
        hallMapper.deleteBatch(ids);
    }

    /**
     * 启用或停用影厅
     * @param status
     * @param id
     */
    @Transactional
    public void startOrStopHall(Integer status, Long id) {
        Hall old=hallMapper.getById(id);
        if(old==null){
            throw new BaseException(MessageConstant.HALL_NOT_FOUND);
        }
        Hall hall=Hall.builder()
                .id(id)
                .status(status)
                .build();
        if(status.equals(StatusConstant.DISABLE)){
            //排片表搜，若有正在进行中的电影，则抛异常，若没有则取消后续未开场的电影TODO
            int count=scheduleMapper.countOnScheduled(id);
            if(count>0){
                throw new BaseException(MessageConstant.HALL_MOVIE_ON_SCHEDULED);
            }
            Schedule schedule=Schedule.builder()
                            .hallId(id)
                            .status(StatusConstant.DISABLE)
                            .build();
            //beginTime去比较现在时间，>则将状态改掉TODO
            int sold = scheduleSeatMapper.countSoldByHallFuture(id);
            if (sold > 0) {
                throw new BaseException(MessageConstant.HALL_MOVIE_ON_SALE);
            }

            scheduleMapper.updateStatusAfterNow(schedule);
            scheduleSeatMapper.releaseByHallFuture(id);
        }
        hallMapper.update(hall);
    }

    /**
     * 条件查询影厅
     * @param type
     * @return
     */
    public List<HallVO> list(Integer type) {
        Hall hall=Hall.builder()
                .type(type)
                .status(StatusConstant.ENABLE)
                .build();
        List<HallVO>HallVOList=hallMapper.getAllHall(hall);
        if(HallVOList.isEmpty()){
            throw new BaseException(MessageConstant.HALL_NOT_FOUND);
        }
        return HallVOList;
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
