package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.dto.MoviePageQueryDTO;
import com.cinema.entity.Movie;
import com.cinema.enumeration.OperationType;
import com.cinema.vo.MovieVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MovieMapper {
    /**
     * 新增电影
     * @param movie
     */
    @AutoFill(OperationType.INSERT)
    void save(Movie movie);

    /**
     * 电影分类查询
     * @param moviePageQueryDTO
     * @return
     */
    Page<MovieVO> pageQuery(MoviePageQueryDTO moviePageQueryDTO);

    /**
     * 查询电影详情
     * @param id
     * @return
     */
    MovieVO getById(Long id);

    /**
     * 修改电影
     * @param movie
     */
    @AutoFill(OperationType.UPDATE)
    void update(Movie movie);

    /**
     * 删除电影
     * @param ids
     */
    void deleteBatch(List<Long> ids);
}
