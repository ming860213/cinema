package com.cinema.service.impl;

import com.cinema.constant.MessageConstant;
import com.cinema.constant.StatusConstant;
import com.cinema.dto.ScheduleDTO;
import com.cinema.dto.ScheduleListDTO;
import com.cinema.dto.SchedulePageQueryDTO;
import com.cinema.entity.Hall;
import com.cinema.entity.Movie;
import com.cinema.entity.Schedule;
import com.cinema.exception.BaseException;
import com.cinema.exception.DeletionNotAllowedException;
import com.cinema.exception.ScheduleConflictException;
import com.cinema.exception.ScheduleNotFoundException;
import com.cinema.mapper.HallMapper;
import com.cinema.mapper.MovieMapper;
import com.cinema.mapper.ScheduleMapper;
import com.cinema.mapper.ScheduleSeatMapper;
import com.cinema.result.PageResult;
import com.cinema.service.ScheduleService;
import com.cinema.vo.ScheduleVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
    @Autowired
    private ScheduleService scheduleService;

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

    /**
     * 排片分页查询
     * @param schedulePageQueryDTO
     * @return
     */
    public PageResult pageQuery(SchedulePageQueryDTO schedulePageQueryDTO) {
        PageHelper.startPage(schedulePageQueryDTO.getPage(),schedulePageQueryDTO.getPageSize());
        Page<ScheduleVO>page=scheduleMapper.pageQuery(schedulePageQueryDTO);
        return new  PageResult(page.getTotal(),page.getResult());
    }

    /**
     * 查询排片详情
     * @param id
     * @return
     */
    public ScheduleVO scheduleDetail(Long id) {
        Schedule schedule=Schedule.builder().id(id).build();
        ScheduleVO scheduleVO=scheduleMapper.getVOById(schedule);
        if(scheduleVO==null){
            throw new ScheduleNotFoundException(MessageConstant.SCHEDULE_NOT_FOUND);
        }
        return scheduleVO;
    }

    /**
     * 修改排片
     * @param scheduleDTO
     */
    @Transactional
    public void update(ScheduleDTO scheduleDTO) {
        Schedule schedule=new Schedule();
        BeanUtils.copyProperties(scheduleDTO,schedule);
        //获取旧的数据
        Schedule old=scheduleMapper.getById(schedule.getId());
        //查找是否更新排片有时间冲突
        int count = scheduleMapper.countConflict(schedule, schedule.getBeginTime(), schedule.getEndTime(), schedule.getId());
        if(count>0){
             throw new ScheduleConflictException(MessageConstant.SCHEDULE_TIME_CONFLICT);
         }
        //查找是否有场次售出
        int cnt =scheduleSeatMapper.countSold(schedule);
        if(cnt>0){
            throw new BaseException(MessageConstant.SCHEDULE_ON_SALE);
        }
        scheduleMapper.update(schedule);
        //是否更新排片将影厅id更新，更新则将schedule_seat表更新
        if(!old.getHallId().equals(schedule.getHallId())){
            scheduleSeatMapper.delete(schedule.getId());
            scheduleSeatMapper.insertByHallId(schedule.getId(),schedule.getHallId());
        }
    }

    /**
     * 批量删除排片
     * @param ids
     */
    @Transactional
    public void delete(List<Long> ids) {
        //判断是否有空请求
        List<Schedule>scheduleList=scheduleMapper.getByIds(ids);
        if(scheduleList.isEmpty()){
            throw new ScheduleNotFoundException(MessageConstant.SCHEDULE_NOT_FOUND);
        }
            //判断是否产生有效订单
            int count = scheduleSeatMapper.ifSold(ids);
            if (count > 0) {
                throw new DeletionNotAllowedException(MessageConstant.SCHEDULE_ON_SALE);
            }
        scheduleSeatMapper.deleteBatch(ids);
        scheduleMapper.deleteBatch(ids);
    }

    /**
     * 取消或恢复排片
     * @param status
     * @param id
     */
    public void startOrStop(Integer status, Long id) {
        Schedule schedule=Schedule.builder()
                .id(id)
                .status(status)
                .build();
        Schedule old=scheduleMapper.getById(id);
        //确认排片存在
        if(old==null){
            throw new ScheduleNotFoundException(MessageConstant.SCHEDULE_NOT_FOUND);
        }

        //状态修改为启用，则进行矛盾检查，若恢复时段有新的排片，则抛异常
        if(status.equals(StatusConstant.ENABLE)){
            int countConflict = scheduleMapper.countConflict(schedule, old.getBeginTime(), old.getEndTime(), schedule.getId());
            if(countConflict>0){
                throw new ScheduleConflictException(MessageConstant.SCHEDULE_TIME_CONFLICT);
            }
        }
        //若排片存在，状态修改为取消，则直接update
        scheduleMapper.update(schedule);

    }

    /**
     * 按条件查询排片
     * @param scheduleListDTO
     * @return
     */
    public List<ScheduleVO> list(ScheduleListDTO scheduleListDTO) {
        Schedule schedule=new Schedule();
        BeanUtils.copyProperties(scheduleListDTO, schedule);
        //排片是否存在
        Schedule old=scheduleMapper.getById(schedule.getId());
        if(old==null){
            throw new ScheduleNotFoundException(MessageConstant.SCHEDULE_NOT_FOUND);
        }
        //存在，则按条件查询排片
        //日期查询
        LocalDate date = scheduleListDTO.getDate();
        LocalDate nextDate=date.plusDays(1);
        List<ScheduleVO>scheduleVOList=scheduleMapper.list(schedule,date,nextDate);
        if(scheduleVOList.isEmpty()){
            throw new ScheduleNotFoundException(MessageConstant.SCHEDULE_NOT_FOUND);
        }
        return  scheduleVOList;
    }
}
