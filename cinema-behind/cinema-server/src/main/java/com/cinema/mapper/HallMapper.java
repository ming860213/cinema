package com.cinema.mapper;

import com.cinema.entity.Hall;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HallMapper {
    /**
     * 插入影厅
     * @param hall
     */
    static void insert(Hall hall) {
    }
}
