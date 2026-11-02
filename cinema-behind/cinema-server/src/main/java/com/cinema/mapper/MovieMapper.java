package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.entity.Movie;
import com.cinema.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MovieMapper {
    /**
     * 新增电影
     * @param movie
     */
    @AutoFill(OperationType.INSERT)
    void save(Movie movie);
}
