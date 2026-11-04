package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.entity.Hall;
import com.cinema.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HallMapper {
    /**
     * 插入影厅
     * @param hall
     */
    @AutoFill(value = OperationType.INSERT)
    void insert(Hall hall);
}
