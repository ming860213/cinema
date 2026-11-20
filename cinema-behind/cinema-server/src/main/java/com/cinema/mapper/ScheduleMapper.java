package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.dto.SchedulePageQueryDTO;
import com.cinema.entity.Movie;
import com.cinema.entity.Schedule;
import com.cinema.enumeration.OperationType;
import com.cinema.vo.ScheduleVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ScheduleMapper {

    /**
     * 排片是否矛盾
     * @param schedule
     * @param begin
     * @param end
     * @param selfId
     */
    int countConflict(Schedule schedule, LocalDateTime begin, LocalDateTime end, Long selfId);

    /**
     * 新增排片
     * @param schedule
     */
    @AutoFill(OperationType.INSERT)
    void insert(Schedule schedule);

    /**
     * 自动取消后续排片
     * @param movie
     */
    void setStatusDisable(Movie movie);

    /**
     * 搜索电影是否有排片
     * @param ids
     * @return
     */
    int countMovie(List<Long> ids);

    /**
     * 排片分页查询
     * @param schedulePageQueryDTO
     * @return
     */
    Page<ScheduleVO> pageQuery(SchedulePageQueryDTO schedulePageQueryDTO);

    /**
     * 查询排片详情
     * @param schedule
     * @return
     */
    ScheduleVO getVOById(Schedule schedule);

    /**
     * 修改影片
     * @param schedule
     */
    void update(Schedule schedule);

    /**
     * 通过id查询排片
     * @param id
     * @return
     */
    @Select("select * from schedule where id=#{id}")
    Schedule getById(Long id);

    /**
     * 通过ids查询排片
     * @param ids
     * @return
     */
    List<Schedule> getByIds(List<Long> ids);

    /**
     * 批量删除影片
     * @param ids
     */
    void deleteBatch(List<Long> ids);

    /**
     * 按条件查询排片
     *
     * @param schedule
     * @param date
     * @param nextDate
     * @return
     */
    List<ScheduleVO> list(Schedule schedule, LocalDate date, LocalDate nextDate);

    /**
     * 搜索是否有排片
     * @param hallId
     * @return
     */
     Integer getIfScheduled(Long hallId);

    /**
     * 查询所有排片
     * @param hallIds
     * @return
     */
    int getCountByIds(List<Long> hallIds);

    /**
     * 查询是否有正在播放的电影
     * @param hallId
     * @return
     */
    int countOnScheduled(Long hallId);

    /**
     * 将后续的排片全部下映
     * @param schedule
     */
    void updateStatusAfterNow(Schedule schedule);

    /**
     * 联表得到电影名字
     * @param id
     * @return
     */
    String getMovieNameById(Long id);

    /**
     * 获取开场时间
     * @param id
     * @return
     */
    @Select("select begin_time from schedule where id=#{id}")
    LocalDateTime getBeginTimeById(Long id);

    /**
     * 获取影厅名字
     * @param scheduleId
     * @return
     */
    String getHallNameById(Long scheduleId);
}
