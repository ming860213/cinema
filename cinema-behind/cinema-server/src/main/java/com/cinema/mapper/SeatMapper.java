package com.cinema.mapper;

import com.cinema.entity.Seat;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SeatMapper {

    /**
     * 批量插入座位
     * @param seats
     */
    void insertBatch(@Param("seats") List<Seat> seats);

    /**
     * 根据影厅id删除座位
     * @param hallId
     */
    void deleteByHallId(Long hallId);
}
