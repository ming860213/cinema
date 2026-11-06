package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.dto.SchedulePageQueryDTO;
import com.cinema.entity.Movie;
import com.cinema.entity.Schedule;
import com.cinema.enumeration.OperationType;
import com.cinema.vo.ScheduleVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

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
}
