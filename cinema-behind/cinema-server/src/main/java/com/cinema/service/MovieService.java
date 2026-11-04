package com.cinema.service;

import com.cinema.dto.MovieDTO;
import com.cinema.dto.MoviePageQueryDTO;
import com.cinema.result.PageResult;
import com.cinema.vo.MovieVO;

import java.util.List;

public interface MovieService {

    /**
     * 新增电影
     * @param movieDTO
     */
    void save(MovieDTO movieDTO);

    /**
     * 电影分页查询
     * @param moviePageQueryDTO
     * @return
     */
    PageResult page(MoviePageQueryDTO moviePageQueryDTO);

    /**
     * 查询电影详情
     * @param id
     * @return
     */
    MovieVO getMovieVO(Long id);

    /**
     * 修改电影
     * @param movieDTO
     */
    void update(MovieDTO movieDTO);

    /**
     * 删除电影
     * @param ids
     */
    void deleteMovie(List<Long> ids);

    /**
     * 上映或下映电影
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);

    /**
     * 查询上映中的电影
     * @param movieDTO
     * @return
     */
    List<MovieVO> getMovieList(MovieDTO movieDTO);

    /**
     * 查询所有电影
     * @param movieDTO
     * @return
     */
    List<MovieVO> getAllMovie(MovieDTO movieDTO);
}
