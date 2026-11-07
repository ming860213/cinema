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
     * @param hallIds
     */
    void deleteByHallIds(List<Long>hallIds);

    /**
     * 获取座位id
     * @param hallIds
     * @return
     */
    List<Long> getIdsByHallIds(List<Long> hallIds);

    /**
     * 根据影厅id删除座位
     * @param hallId
     */
    void deleteByHallId(@Param("hallId") Long hallId);
}
